package com.example.demo.serviceimpl;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.entity.FileEntity;
import com.example.demo.entity.UserRegister;
import com.example.demo.entitymongo.UserRegistermongo;
import com.example.demo.model.UserDataResponse;
import com.example.demo.model.UserRequestDto;
import com.example.demo.repoitory.FileRepository;
import com.example.demo.repoitory.UserRegisterRepo;
import com.example.demo.repoitorymongo.UserRegisterMongoRepoo;
import com.example.demo.service.UserRegisterService;

@Service
public class UserRegisterServiceimpl implements UserRegisterService {

	@Autowired
	private UserRegisterRepo userRegisterRepo;
	
	@Autowired
	UserRegisterMongoRepoo userRegisterMongoRepoo;
	
	@Autowired
	private FileRepository fileRepository;

	@Override
	public UserRegister insertUserRegister(UserRequestDto userRequestDto) {
	    UserRegister user = new UserRegister();

	    try {
	        user.setFirstName(userRequestDto.getFirstName());
	        user.setLastName(userRequestDto.getLastName());
	        user.setEmail(userRequestDto.getEmail());

	        // Encode password before saving
	        String encodedPassword = Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes());
	        user.setPassword(encodedPassword);

	        user.setContactId(userRequestDto.getContactId());

	        // Save to MySQL
	        UserRegister savedUser = userRegisterRepo.save(user);

	        // Save to MongoDB
	        UserRegistermongo userMongo = new UserRegistermongo();
	        userMongo.setFirstName(userRequestDto.getFirstName());
	        userMongo.setLastName(userRequestDto.getLastName());
	        userMongo.setEmail(userRequestDto.getEmail());
	        userMongo.setPassword(encodedPassword);
	        userMongo.setContactId(userRequestDto.getContactId());

	        userRegisterMongoRepoo.save(userMongo);

	        return savedUser; // return the saved object

	    } catch (Exception e) {
	        // Log the exception instead of just printing
	        e.printStackTrace();
	        // Optionally, throw a custom exception
	        throw new RuntimeException("Failed to register user", e);
	    }
	}


	@Override
	public UserDataResponse getUserById(Long id) {
		Optional<UserRegister> userData = userRegisterRepo.findById(id);
		if (userData.isPresent()) {
			UserRegister user = userData.get();
			return new UserDataResponse(user.getId(),user.getFirstName(), user.getLastName(), user.getEmail());
		} else {
			return null;
		}
	}

	@Override
	public UserRegister checkUserLogin(UserRequestDto userRequestDto) {
		try {
			UserRegister user = userRegisterRepo.findByEmail(userRequestDto.getEmail());
			if (user != null) {
				String password = new String(Base64.getDecoder().decode(user.getPassword()));
				if (password.equals(userRequestDto.getPassword())) {
					return user;
				} else {
					return null;
				}
			} else {
				return null;
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public List<UserRegister> getAllUsers() {
		return userRegisterRepo.findAll();
	}

	@Override
	public Optional<UserRegister> getUserGraphQlById(Long id) {
		return userRegisterRepo.findById(id);
	}

	@Override
	public UserRegister createUser(UserRegister user) {
		return userRegisterRepo.save(user);
	}

	@Override
	public UserRegister updateUser(Long id, UserRegister updatedUser) {
		return userRegisterRepo.findById(id).map(user -> {
			if (updatedUser.getFirstName() != null)
				user.setFirstName(updatedUser.getFirstName());
			if (updatedUser.getLastName() != null)
				user.setLastName(updatedUser.getLastName());
			if (updatedUser.getEmail() != null)
				user.setEmail(updatedUser.getEmail());
			if (updatedUser.getPassword() != null)
				user.setPassword(updatedUser.getPassword());
			if (updatedUser.getContactId() != null)
				user.setContactId(updatedUser.getContactId());
			return userRegisterRepo.save(user);
		}).orElse(null);
	}

	@Override
	    public boolean deleteUser(Long id) {
	        if (userRegisterRepo.existsById(id)) {
	        	userRegisterRepo.deleteById(id);
	            return true;
	        }
	        return false;
	    }

	@Override
		public UserRegister uploadMultiUserRegister(UserRequestDto userRequestDto, MultipartFile[] files) {
			UserRegister user = new UserRegister();
		
			    user.setFirstName(userRequestDto.getFirstName());
				user.setLastName(userRequestDto.getLastName());
				user.setEmail(userRequestDto.getEmail());
				user.setPassword(Base64.getEncoder().encodeToString(userRequestDto.getPassword().getBytes()));
				user.setContactId(userRequestDto.getContactId());
				userRegisterRepo.save(user);
				
				if(files!=null && files.length>0)
				{
					for(MultipartFile multipartfile:files)
					{
						FileEntity fss= new FileEntity();
						fss.setFileName(multipartfile.getOriginalFilename());
						fss.setFileType(multipartfile.getContentType());
						try {
							fss.setData(multipartfile.getBytes());
						} catch (IOException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					    fileRepository.save(fss);

					        return user;
					}
				}
				return user;
			
	}

	@Override
	@Cacheable(value="getAllUsers")
	public List<UserRegister> getAllUsersData() {
		List<UserRegister> list = userRegisterRepo.findAll();
        System.err.println("Fetching Data from database......");
        return list;
	}
}
