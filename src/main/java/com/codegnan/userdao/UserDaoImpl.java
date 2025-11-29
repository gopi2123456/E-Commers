package com.codegnan.userdao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.codegnan.userdto.UserDto;
import com.codegnan.util.DBUtil;

	public class UserDaoImpl implements UserDao {

	    private static final String INSERT_SQL =
	            "INSERT INTO users(name, email, password, mobile, address) VALUES (?, ?, ?, ?, ?)";

	    private static final String LOGIN_SQL =
	            "SELECT id, name, email, password, mobile, address FROM users WHERE email=? AND password=?";

	    private static final String CHECK_EMAIL_SQL =
	            "SELECT id FROM users WHERE email=?";
	    private static final String UPDATE_SQL =
	            "UPDATE users SET name=?, email=?, mobile=?, address=? WHERE id=?";

	    private static final String DELETE_SQL =
	            "DELETE FROM users WHERE id=?";

	    private static final String FIND_BY_ID_SQL =
	            "SELECT id, name, email, password, mobile, address FROM users WHERE id=?";


	    @Override
	    public int register(UserDto user) {
	        try (Connection con = DBUtil.getConnection();
	             PreparedStatement ps = con.prepareStatement(INSERT_SQL)) {

	            ps.setString(1, user.getName());
	            ps.setString(2, user.getEmail());
	            ps.setString(3, user.getPassword());
	            ps.setString(4, user.getMobile());
	            ps.setString(5, user.getAddress());

	            return ps.executeUpdate(); // 1 = success, 0 = fail

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return 0;
	    }


	    @Override
	    public UserDto login(String email, String password) {
	        try (Connection con = DBUtil.getConnection();
	             PreparedStatement ps = con.prepareStatement(LOGIN_SQL)) {

	            ps.setString(1, email);
	            ps.setString(2, password);

	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {

	                    UserDto user = new UserDto();
	                    user.setId(rs.getInt("id"));
	                    user.setName(rs.getString("name"));
	                    user.setEmail(rs.getString("email"));
	                    user.setPassword(rs.getString("password"));
	                    user.setMobile(rs.getString("mobile"));
	                    user.setAddress(rs.getString("address"));

	                    return user;  // login success
	                }
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return null; // login failed
	    }


	    public boolean existsByEmail(String email) {
	        try (Connection con = DBUtil.getConnection();
	             PreparedStatement ps = con.prepareStatement(CHECK_EMAIL_SQL)) {

	            ps.setString(1, email);

	            try (ResultSet rs = ps.executeQuery()) {
	                return rs.next(); // true if email exists
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }

	        return false;
	    }


		
	    @Override
	    public int update(UserDto user) {
	        try (Connection con = DBUtil.getConnection();
	             PreparedStatement ps = con.prepareStatement(UPDATE_SQL)) {

	            ps.setString(1, user.getName());
	            ps.setString(2, user.getEmail());
	            ps.setString(3, user.getMobile());
	            ps.setString(4, user.getAddress());
	            ps.setInt(5, user.getId());

	            return ps.executeUpdate(); // returns 1 if updated, 0 if not

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return 0;
	    }

	    @Override
	    public int delete(int id) {
	        try (Connection con = DBUtil.getConnection();
	             PreparedStatement ps = con.prepareStatement(DELETE_SQL)) {

	            ps.setInt(1, id);
	            return ps.executeUpdate(); // returns 1 if deleted

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return 0;
	    }

	    @Override
	    public UserDto findById(int id) {
	        try (Connection con = DBUtil.getConnection();
	             PreparedStatement ps = con.prepareStatement(FIND_BY_ID_SQL)) {

	            ps.setInt(1, id);

	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    UserDto user = new UserDto();
	                    user.setId(rs.getInt("id"));
	                    user.setName(rs.getString("name"));
	                    user.setEmail(rs.getString("email"));
	                    user.setPassword(rs.getString("password"));
	                    user.setMobile(rs.getString("mobile"));
	                    user.setAddress(rs.getString("address"));
	                    return user;
	                }
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	}



