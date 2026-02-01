package lab.lab5.controller;
import lab.lab5.service.CookieService;
import lab.lab5.service.ParamService;
import lab.lab5.service.SessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AccountController {
    @Autowired
    CookieService cookieService;
    @Autowired
    ParamService paramService;
    @Autowired
    SessionService sessionService;

    // Đổi tên thành loginForm để tránh trùng lặp
    @GetMapping("/account/login")
    public String loginForm(Model model) {
        String username = cookieService.getValue("user");
        if (!username.isEmpty()) {
            model.addAttribute("username", username);
        }
        return "account/login";
    }

    // Đổi tên thành loginSubmit để xử lý POST
    @PostMapping("/account/login")
    public String loginSubmit(Model model) {
        String un = paramService.getString("username", "");
        String pw = paramService.getString("password", "");
        boolean rm = paramService.getBoolean("remember", false);

        if (un.equals("poly") && pw.equals("123")) {
            sessionService.set("username", un);
            if (rm) {
                cookieService.add("user", un, 10 * 24);
            } else {
                cookieService.remove("user");
            }
            model.addAttribute("message", "Login successfully!");
        } else {
            model.addAttribute("message", "Invalid username or password");
        }
        return "account/login";
    }
}