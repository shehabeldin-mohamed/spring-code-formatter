package com.spring.tpo08.Controller;

import com.google.googlejavaformat.java.FormatterException;
import com.spring.tpo08.Model.CodeStorageService;
import com.spring.tpo08.Model.FormatService;
import com.spring.tpo08.Model.FormattedCode;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.view.RedirectView;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Optional;


@Controller
public class FormatController {

    private final FormatService formatter;
    private final CodeStorageService storageService;

    public FormatController(FormatService formatter, CodeStorageService storageService) {
        this.formatter = formatter;
        this.storageService = storageService;
    }

    @GetMapping("/addCode")
    public String home(Model model) {
        model.addAttribute("formattedCode", new FormattedCode());
        return "addCode";
    }

    @PostMapping("/addCode")
    public RedirectView formatCode(@RequestParam(required = false) String id,
                                   @RequestParam(required = false) String originalCode,
                                   @RequestParam(defaultValue = "0") int days,
                                   @RequestParam(defaultValue = "0") int hours,
                                   @RequestParam(defaultValue = "0") int minutes,
                                   @RequestParam(defaultValue = "0") int seconds) {
        long durationSeconds = days * 86400L + hours * 3600L + minutes * 60L + seconds;

        if (durationSeconds < 10 || durationSeconds > 7776000) {
            return new RedirectView("/invalidDuration", true, false);
        }

        try {
            String formatted = formatter.format(originalCode);
            FormattedCode code = new FormattedCode(id, originalCode, formatted, durationSeconds);
            if (storageService.saveCode(code)) {
                return new RedirectView("/view?id=" + id, true, false);
            }
            return new RedirectView("/invalid", true, false);
        } catch (FormatterException e) {
            String msg = e.getMessage();
            String encodedMsg = URLEncoder.encode(msg, StandardCharsets.UTF_8);
            System.out.println("Error: " + encodedMsg);
            return new RedirectView("/errors?message=" + encodedMsg, true, false);
        }
    }

    @GetMapping("/view")
    public String viewCode(@RequestParam(required = false) String id, Model model) {
        Optional<FormattedCode> codeOpt = storageService.findById(id);
        if (codeOpt.isEmpty()) {
            return "expiredCode";
        }

        model.addAttribute("code", codeOpt.get());
        return "viewCode";
    }

    @GetMapping("/loadCode")
    public String loadCodeForm() {
        return "loadCode";
    }

    @GetMapping("/expiredCode")
    public String expiredCode() {
        return "expiredCode";
    }

    @GetMapping("/invalid")
    public String invalid() {
        return "invalidId";
    }

    @GetMapping("/invalidDuration")
    public String invalidDuration() {
        return "invalidDuration";
    }

    @GetMapping("/errors")
    public String error(@RequestParam(required = false) String message, Model model) {
        if(message!=null )model.addAttribute("errorMessage", message);
        return "error";
    }

}
