package vn.edu.eaut.lab8.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import vn.edu.eaut.lab8.model.Sach;

@Named("sachBean")
@RequestScoped
public class SachBean {

    private Sach sach = new Sach();

    public Sach getSach() {
        return sach;
    }

    public void setSach(Sach sach) {
        this.sach = sach;
    }

    public String save() {
        System.out.println("Đã lưu sách:");
        System.out.println("Mã sách: " + sach.getMaSach());
        System.out.println("Tên sách: " + sach.getTenSach());
        System.out.println("Tác giả: " + sach.getTacGia());
        System.out.println("Năm xuất bản: " + sach.getNamXuatBan());

        return "sach-form?faces-redirect=true";
    }
}