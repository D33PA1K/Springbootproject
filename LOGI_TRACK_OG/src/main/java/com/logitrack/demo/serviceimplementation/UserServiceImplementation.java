package com.logitrack.demo.serviceimplementation;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.logitrack.demo.dto.UserDto;
import com.logitrack.demo.entity.AuditLog;
import com.logitrack.demo.entity.User;
import com.logitrack.demo.enumeration.EntityType;
import com.logitrack.demo.enumeration.Role;
import com.logitrack.demo.repository.AuditLogRepository;
import com.logitrack.demo.repository.UserRepository;
import com.logitrack.demo.service.UserService;
 
@Service
public class UserServiceImplementation implements UserService {
 
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	AuditLogRepository auditLogRepository;
	
	@Override
	public UserDto addUser(UserDto userDto) {
		User user = new User();
		user.setName(userDto.getName());
		user.setRole(userDto.getRole());
		user.setEmail(userDto.getEmail());
		user.setPhone(userDto.getPhone());
		user.setHubID(userDto.getHubID());
		user.setStatus(userDto.getStatus());
		User resultUser = userRepository.save(user);
		userDto.setUserID(resultUser.getUserID());
		
		AuditLog userAuditLog = new AuditLog();
		userAuditLog.setAction("CREATE");
		userAuditLog.setEntityType(EntityType.USER);
		userAuditLog.setUserID(user.getUserID());
		
		auditLogRepository.save(userAuditLog);
		
		
		return userDto;
	}
 
}