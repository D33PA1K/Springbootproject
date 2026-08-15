package com.deepak.springboot.serviceimpl;

import java.util.ArrayList;
import java.util.List;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.deepak.springboot.dto.UserDto;
import com.deepak.springboot.dto.AuditLogDto;
import com.deepak.springboot.dto.AuthLogin;
import com.deepak.springboot.entity.User;
import com.deepak.springboot.repository.UserRepository;
import com.deepak.springboot.security.JwtUtil;
import com.deepak.springboot.service.AuditLogService;
import com.deepak.springboot.service.UserService;
 
@Service
public class UserServiceImplementation implements UserService{
	@Autowired
	JwtUtil jwtUtil;
	@Autowired
	UserRepository urepo;
	@Autowired
	AuditLogService auditService;
 
	@Override
	public UserDto insertUser(UserDto Udto) {
		User u  = new User();
		u.setName(Udto.getName());
		u.setBranchId(Udto.getBranchId());
		u.setEmail(Udto.getEmail());
		u.setPhone(Udto.getPhone());
		u.setRole(Udto.getRole());
		u.setStatus(Udto.getStatus());
		u.setPassword(Udto.getPassword());
		 User uRes = urepo.save(u);
	    UserDto ud = new UserDto();
	    ud.setUserId(uRes.getUserId());
	    ud.setName(uRes.getName());
	    ud.setBranchId(uRes.getBranchId());
	    ud.setEmail(uRes.getEmail());
	    ud.setPhone(uRes.getPhone());
	    ud.setRole(uRes.getRole());
	    ud.setStatus(uRes.getStatus());
	    ud.setPassword(uRes.getPassword());
	    AuditLogDto auditDto = new AuditLogDto();
	    auditDto.setAction("CREATE");
	    auditDto.setModule("USER_MODULE");
	    auditDto.setIpAddress("127.0.0.1");
	    auditDto.setUser(uRes);
	    try {
	    	auditService.saveLog(auditDto);
	    }
	    catch(Exception e) {
	    	e.printStackTrace();
	    }
 
	    return ud;
 
 
	}
 
	@Override
	public String checkLogin(AuthLogin authLogin) throws Exception {
//		urepo.validate(authLogin.getEmail(), authLogin.getPassword()).orElseThrow(()->
//		new Exception("User not found"));
		User user = urepo.validate(authLogin.getEmail(), authLogin.getPassword()).orElseThrow(()->new Exception("User not Found"));
		String token = jwtUtil.generateToken(
				user.getEmail(),
				user.getRole()+" " // we giving empty string in null place for role based access
				);
		System.out.println(token);
		return token;
	}
 
	@Override
	public List<UserDto> getAllUsers() {
		List<User> allUser = urepo.findAll();
		List<UserDto> allUserDto = new ArrayList<>();
		for(User user: allUser) {
			UserDto dto = new UserDto();
			dto.setUserId(user.getUserId());
			dto.setName(user.getName());
			dto.setPhone(user.getPhone());
			dto.setEmail(user.getEmail());
			dto.setBranchId(user.getBranchId());
			dto.setPassword(user.getPassword());
			dto.setRole(user.getRole());
			dto.setStatus(user.getStatus());
			allUserDto.add(dto);
		}
		return allUserDto;
	}
 
	@Override
	public UserDto getUserById(Integer userId) throws Exception{
		User user = urepo.findById(userId).orElseThrow(()->new Exception("User not Found"));
		UserDto dto = new UserDto();
		dto.setUserId(user.getUserId());
		dto.setName(user.getName());
		dto.setEmail(user.getEmail());
		dto.setBranchId(user.getBranchId());
		dto.setPhone(user.getPhone());
		dto.setRole(user.getRole());
		dto.setStatus(user.getStatus());
		return dto;
 
	}
 
	@Override
	public UserDto updateUser(Integer id, UserDto userDto) {

 
		User user = urepo.findById(id).orElseThrow(() -> new RuntimeException("User not found with ID: " + id));

 
		if (userDto.getName() != null) {
        user.setName(userDto.getName());
    }
 
		if (userDto.getEmail() != null) {
        user.setEmail(userDto.getEmail());
    }
 
 
		if (userDto.getPhone() != null) {
        user.setPhone(userDto.getPhone());
    }
 
    if (userDto.getBranchId() != null) {
        user.setBranchId(userDto.getBranchId());
    }
 
    if (userDto.getRole() != null) {
        user.setRole(userDto.getRole());
    }
 
    if (userDto.getStatus() != null) {
        user.setStatus(userDto.getStatus());
    }
 
    if (userDto.getPassword() != null) {
        user.setPassword(userDto.getPassword());
    }
    User uRes = urepo.save(user);
		 UserDto ud = new UserDto();
		    ud.setUserId(uRes.getUserId());
		    ud.setName(uRes.getName());
		    ud.setBranchId(uRes.getBranchId());
		    ud.setEmail(uRes.getEmail());
		    ud.setPhone(uRes.getPhone());
		    ud.setRole(uRes.getRole());
		    ud.setStatus(uRes.getStatus());
		    ud.setPassword(uRes.getPassword());
		    return ud;
	}
 
	@Override
	public void deleteUser(Integer id) throws Exception {
		User user = urepo.findById(id).orElseThrow(()->new Exception("Cannot find Id"));
		urepo.delete(user);
	}
 
}
