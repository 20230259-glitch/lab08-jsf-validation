package vn.edu.eaut.lab8.bean;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import vn.edu.eaut.lab8.model.SinhVien;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Named("sinhVienBean")
@SessionScoped
public class SinhVienBean implements Serializable {

    private List<SinhVien> dsSinhVien = new ArrayList<>();

    // Danh sách lớp
    private List<String> dsLop = new ArrayList<>();

    private SinhVien sinhVien = new SinhVien();

    private boolean editing = false;

    private String keyword;

    public SinhVienBean() {

        // =========================
        // DANH SÁCH LỚP
        // =========================

        dsLop.add("K16A");
        dsLop.add("K16B");
        dsLop.add("K17A");
        dsLop.add("K17B");

        // =========================
        // DANH SÁCH SINH VIÊN
        // =========================

        dsSinhVien.add(new SinhVien(
                1,
                "SV001",
                "Nguyễn Văn An",
                "an@gmail.com",
                "K16A"
        ));

        dsSinhVien.add(new SinhVien(
                2,
                "SV002",
                "Trần Thị Bình",
                "binh@gmail.com",
                "K16B"
        ));

        dsSinhVien.add(new SinhVien(
                3,
                "SV003",
                "Lê Văn Cường",
                "cuong@gmail.com",
                "K17A"
        ));

        dsSinhVien.add(new SinhVien(
                4,
                "SV004",
                "Phạm Thị Dung",
                "dung@gmail.com",
                "K17B"
        ));
    }

    // =========================
    // GETTER / SETTER
    // =========================

    public List<SinhVien> getDsSinhVien() {
        return dsSinhVien;
    }

    public void setDsSinhVien(List<SinhVien> dsSinhVien) {
        this.dsSinhVien = dsSinhVien;
    }

    public List<String> getDsLop() {
        return dsLop;
    }

    public SinhVien getSinhVien() {
        return sinhVien;
    }

    public void setSinhVien(SinhVien sinhVien) {
        this.sinhVien = sinhVien;
    }

    public boolean isEditing() {
        return editing;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    // =========================
    // TÌM KIẾM
    // =========================

    public void search() {

        if (keyword == null || keyword.trim().isEmpty()) {
            return;
        }

        String key = keyword.trim().toLowerCase();

        List<SinhVien> ketQua = dsSinhVien.stream()
                .filter(sv ->
                        sv.getHoTen().toLowerCase().contains(key)
                                || sv.getLop().toLowerCase().contains(key)
                )
                .collect(Collectors.toList());

        dsSinhVien = ketQua;
    }

    // =========================
    // RESET TÌM KIẾM
    // =========================

    public void resetSearch() {

        keyword = "";

        dsSinhVien = new ArrayList<>();

        dsSinhVien.add(new SinhVien(
                1,
                "SV001",
                "Nguyễn Văn An",
                "an@gmail.com",
                "K16A"
        ));

        dsSinhVien.add(new SinhVien(
                2,
                "SV002",
                "Trần Thị Bình",
                "binh@gmail.com",
                "K16B"
        ));

        dsSinhVien.add(new SinhVien(
                3,
                "SV003",
                "Lê Văn Cường",
                "cuong@gmail.com",
                "K17A"
        ));

        dsSinhVien.add(new SinhVien(
                4,
                "SV004",
                "Phạm Thị Dung",
                "dung@gmail.com",
                "K17B"
        ));
    }

    // =========================
    // THÊM
    // =========================

    public String save() {

        int id = dsSinhVien.size() + 1;

        sinhVien.setId(id);

        dsSinhVien.add(sinhVien);

        sinhVien = new SinhVien();

        return "sinhvien-list?faces-redirect=true";
    }

    // =========================
    // SỬA
    // =========================

    public String edit(int id) {

        for (SinhVien sv : dsSinhVien) {

            if (sv.getId() == id) {

                sinhVien = new SinhVien(
                        sv.getId(),
                        sv.getMaSinhVien(),
                        sv.getHoTen(),
                        sv.getEmail(),
                        sv.getLop()
                );

                editing = true;

                break;
            }
        }

        return "sinhvien-form?faces-redirect=true";
    }

    // =========================
    // CẬP NHẬT
    // =========================

    public String update() {

        for (int i = 0; i < dsSinhVien.size(); i++) {

            if (dsSinhVien.get(i).getId() == sinhVien.getId()) {

                dsSinhVien.set(i, sinhVien);

                break;
            }
        }

        sinhVien = new SinhVien();

        editing = false;

        return "sinhvien-list?faces-redirect=true";
    }

    // =========================
    // XÓA
    // =========================

    public String delete(int id) {

        dsSinhVien.removeIf(sv -> sv.getId() == id);

        return null;
    }

    // =========================
    // HỦY
    // =========================

    public String cancelEdit() {

        sinhVien = new SinhVien();

        editing = false;

        return "sinhvien-list?faces-redirect=true";
    }
}