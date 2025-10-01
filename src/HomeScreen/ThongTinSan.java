package HomeScreen;

public class ThongTinSan {

    private String fullName;
    private String sdt;
    private String loaiSan;
    private String ngayGioThueSan;
    private int soGioThue;
    private double giaThue;

    public ThongTinSan() {
    }

    public ThongTinSan(String fullName, String sdt, String loaiSan, String ngayGioThueSan, int soGioThue, double giaThue) {
        this.fullName = fullName;
        this.sdt = sdt;
        this.loaiSan = loaiSan;
        this.ngayGioThueSan = ngayGioThueSan;
        this.soGioThue = soGioThue;
        this.giaThue = giaThue;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getSdt() {
        return sdt;
    }

    public void setSdt(String sdt) {
        this.sdt = sdt;
    }

    public String getLoaiSan() {
        return loaiSan;
    }

    public void setLoaiSan(String loaiSan) {
        this.loaiSan = loaiSan;
    }

    public String getNgayGioThueSan() {
        return ngayGioThueSan;
    }

    public void setNgayGioThueSan(String ngayGioThueSan) {
        this.ngayGioThueSan = ngayGioThueSan;
    }

    public int getSoGioThue() {
        return soGioThue;
    }

    public void setSoGioThue(int soGioThue) {
        this.soGioThue = soGioThue;
    }
    public double getGiaThue(){
        return giaThue;
    }
    public void setGiaThue(double giaThue){
        this.giaThue = giaThue;
    }

    


}
