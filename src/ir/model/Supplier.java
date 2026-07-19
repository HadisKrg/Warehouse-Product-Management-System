package ir.model;

import java.util.Objects;

public class Supplier extends BaseModel<Long>{
    private String companyName;
    private String phone;

    public Supplier(Long id,String companyName, String phone) {
        setId(id);
        this.companyName = companyName;
        this.phone = phone;
    }

    public Supplier(String companyName, String phone) {
        this.companyName = companyName;
        this.phone = phone;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        if (!super.equals(object)) return false;
        Supplier supplier = (Supplier) object;
        return Objects.equals(companyName, supplier.companyName) && Objects.equals(phone, supplier.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), companyName, phone);
    }

    @Override
    public String toString() {
        return "Supplier{" +
                "id='" + getId() + '\'' +
                "companyName='" + companyName + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}
