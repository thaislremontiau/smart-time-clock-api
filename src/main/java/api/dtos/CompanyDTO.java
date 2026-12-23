package api.dtos;

public class CompanyDTO {

    private Long id;
    private String companyName;
    private String abn;

    public CompanyDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAbn() {
        return abn;
    }

    public void setAbn(String abn) {
        this.abn = abn;
    }

    @Override
    public String toString() {
        return "CompanyDTO [id=" + id + ", companyName=" + companyName + ", abn=" + abn + "]";
    }
}
