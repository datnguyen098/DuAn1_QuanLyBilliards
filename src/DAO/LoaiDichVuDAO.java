package DAO;

import Entity.LoaiDichVu;
import java.util.ArrayList;
import java.util.List;
import utils.KetNoiDB;
import java.sql.*;

public class LoaiDichVuDAO {

    public static List<LoaiDichVu> readLoaiDichVu() {
        List<LoaiDichVu> LDVlst = new ArrayList<>();
        String sql = "select * from LoaiDichVu";
        try (Connection con = KetNoiDB.getConnectDB(); PreparedStatement ps = con.prepareStatement(sql)) {
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
            int ID = rs.getInt("ID");
            String TenLoaiDichVu = rs.getString("TenLoaiDichVu");
            LoaiDichVu ldv = new LoaiDichVu(ID, TenLoaiDichVu);
            LDVlst.add(ldv);
            }
            return LDVlst;
        } catch (Exception e) {
            e.printStackTrace();
            return LDVlst;
        }
    }
    public static int CreateLoaiDichVu(String TenLoaiDichVu){
    String sql = "insert into LoaiDichVu values (?)";
        try (Connection con = KetNoiDB.getConnectDB(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, TenLoaiDichVu);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
    public static int DeleteLoaiDichVu(String TenLoaiDichVu){
        String sql = "delete from LoaiDichVu where TenLoaiDichVu = ?";
         try (Connection con = KetNoiDB.getConnectDB(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, TenLoaiDichVu);
            return ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
