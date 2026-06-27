package dao;

import model.Member;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO {

    // -------------------- ADD MEMBER --------------------

    public boolean addMember(Member member) {

        String sql =
                "INSERT INTO members(id,name,phone,email) VALUES(?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, member.getId());
            ps.setString(2, member.getName());
            ps.setString(3, member.getPhone());
            ps.setString(4, member.getEmail());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- UPDATE MEMBER --------------------

    public boolean updateMember(Member member) {

        String sql =
                "UPDATE members SET name=?,phone=?,email=? WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, member.getName());
            ps.setString(2, member.getPhone());
            ps.setString(3, member.getEmail());
            ps.setInt(4, member.getId());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- DELETE MEMBER --------------------

    public boolean deleteMember(int id) {

        String sql =
                "DELETE FROM members WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- GET MEMBER BY ID --------------------

    public Member getMemberById(int id) {

        String sql =
                "SELECT * FROM members WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return extractMember(rs);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }

    // -------------------- GET ALL MEMBERS --------------------

    public List<Member> getAllMembers() {

        List<Member> members = new ArrayList<>();

        String sql =
                "SELECT * FROM members";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                members.add(extractMember(rs));

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return members;

    }

    // -------------------- SEARCH MEMBER BY NAME --------------------

    public List<Member> searchMemberByName(String name) {

        List<Member> members = new ArrayList<>();

        String sql =
                "SELECT * FROM members WHERE name LIKE ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + name + "%");

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                members.add(extractMember(rs));

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return members;

    }

    // -------------------- CHECK MEMBER EXISTS --------------------

    public boolean isMemberExists(int id) {

        String sql =
                "SELECT id FROM members WHERE id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- CHECK EMAIL --------------------

    public boolean isEmailExists(String email) {

        String sql =
                "SELECT email FROM members WHERE email=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, email);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return false;

    }

    // -------------------- RESULTSET TO MEMBER --------------------

    private Member extractMember(ResultSet rs)
            throws SQLException {

        return new Member(

                rs.getInt("id"),

                rs.getString("name"),

                rs.getString("phone"),

                rs.getString("email")

        );

    }

}