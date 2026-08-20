package vn.edu.eaut.lab8.bean;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;
import vn.edu.eaut.lab8.model.Product;

@Named("productBean")
@RequestScoped
public class ProductBean {

    private Product product = new Product();

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    public String save() {

        System.out.println("Đã lưu sản phẩm:");
        System.out.println("Mã: " + product.getMa());
        System.out.println("Tên: " + product.getTen());
        System.out.println("Giá: " + product.getGia());
        System.out.println("Số lượng: " + product.getSoLuong());

        return null;
    }
}