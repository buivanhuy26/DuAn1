

package Repository.Internal;
import DBContext.DBContext;
import Model.Internal.KhachHangModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;


public class KhachHangRepo {
    
    private Connection conn;
    private PreparedStatement ps;
    private ResultSet rs;
    
    public KhachHangRepo(){
        try {
            conn = DBContext.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public ArrayList<KhachHangModel> getAllKhachHang(String keyword){
        ArrayList<KhachHangModel> list = new ArrayList<>();
        try {
            ps = conn.prepareStatement ("SELECT id, maKhachHang, hoTen, soDienThoai, ngayTao, ngaySua from KhachHang "
                    + "WHERE (maKhachHang LIKE '%" + keyword + "%' "
                            + "OR hoTen LIKE '%" + keyword + "%' "
                                    + "OR soDienThoai LIKE '%" + keyword + "%')");
            rs = ps.executeQuery();
            while (rs.next()) {   
                KhachHangModel kh = new KhachHangModel(rs.getInt(1), rs.getString(2), rs.getString(3)
                                                            , rs.getString(4), rs.getString(5), rs.getString(6));
                list.add(kh);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
        return list;
    }
    
     public int themKhachHang(KhachHangModel m, String ma) {
        try {
            
            ps = conn.prepareStatement("INSERT INTO KhachHang (maKhachHang, hoTen, soDienThoai, ngayTao, trangThai) VALUES (?, ?, ?, GETDATE(), 0)");
            
            ps.setString(1, ma);
            ps.setString(2, m.getHoTen());
            ps.setString(3, m.getSoDienThoai());
            
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
//    public int capNhatKhachHang(KhachHangModel m) {
//        try {
//            
//            ps = conn.prepareStatement("UPDATE KhachHang SET hoTen = ?, soDienThoai = ?, ngaySua = GETDATE() WHERE maKhachHang = ?");
//            ps.setString(1, m.getHoTen());
//            ps.setString(2, m.getSoDienThoai());
//            ps.setString(3, m.getMaKhachHang());
//            
//            return ps.executeUpdate();
//        } catch (Exception e) {
//            e.printStackTrace();
//            return 0;
//        }
//    }
    
//    public KhachHangModel getIdKhachHang(int id){
//        KhachHangModel model = new KhachHangModel();
//        try {
//            ps = conn.prepareStatement ("SELECT maKhachHang, hoTen, soDienThoai, ngayTao, ngaySua from KhachHang WHERE id = ?");
//            
//            ps.setInt(1, id);
//            
//            rs = ps.executeQuery();
//            
//            if (rs.next()) {  
//                
//                model = new KhachHangModel(rs.getString(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5));
//            }
//            return model;
//        } catch (Exception e) {
//            e.printStackTrace();
//            return null;
//        }
//    }
    
    public int stt() {
        try {
            ps = conn.prepareStatement("SELECT * FROM KhachHang");
            
            rs = ps.executeQuery();
            
            int index = 0;
            
            while (rs.next()) {                
                index++;
            }
            return index + 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    public String createMaKhachHang() {
        String ma;
        
        if (stt() < 10) {
            ma = "KH00" + String.valueOf(stt());
        } else if (stt() < 100) {
            ma = "KH0" + String.valueOf(stt());
        }else {
            ma = "KH" + String.valueOf(stt());
        }
        return ma;
    }
}
