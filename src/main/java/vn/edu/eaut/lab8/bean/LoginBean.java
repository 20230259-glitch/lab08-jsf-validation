package vn.edu.eaut.lab8.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Named;

@Named("loginBean")
@RequestScoped
public class LoginBean {

    private String username;
    private String password;

    public String login() {

        FacesContext context = FacesContext.getCurrentInstance();

        // Tài khoản mẫu
        if ("admin".equals(username) && "123456".equals(password)) {

            // Đăng nhập đúng
            return "index?faces-redirect=true";
        }

        // Đăng nhập sai
        context.addMessage(
                null,
                new FacesMessage(
                        FacesMessage.SEVERITY_ERROR,
                        "Đăng nhập thất bại",
                        "Tên đăng nhập hoặc mật khẩu không đúng!"
                )
        );

        return null;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
