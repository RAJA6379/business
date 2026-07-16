package edu.jsp.Payment_Details.Entity;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import jakarta.persistence.Cacheable;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_details")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE) 
public class UserEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int user_id;
	@Column(unique = true,nullable = false)
	private String username;
	@Column(name="contact")
	private long contact;
	@Column(name = "active_flag")
	private int activeFlag;
	@Column(name = "update_by")
	private String updateBy;
	@Column(name = "update_at")
	private LocalDateTime updateAt;
	@Column(name = "password")
	private String  password;
	 @OneToMany(mappedBy = "userEntity",cascade = CascadeType.ALL)
	private List <PaymentEntity> payment;
	
	public List<PaymentEntity> getPayment() {
		return payment;
	}
	 public void setPayment(List<PaymentEntity> payment) {
		 this.payment = payment;
	 }
	public int getUser_id() {
		return user_id;
	}
	public void setUser_id(int user_id) {
		this.user_id = user_id;
	}
	public int getId() {
		return user_id ;
	}
	public void setId(int id) {
		this. user_id = id;
	}
	public String getUsername() {
		return username;
	}
	public void setUsername(String username) {
		this.username = username;
	}
	public long getContact() {
		return contact;
	}
	public void setContact(long contact) {
		this.contact = contact;
	}
	public int getActiveFlag() {
		return activeFlag;
	}
	public void setActiveFlag(int activeFlag) {
		this.activeFlag = activeFlag;
	}
	public String getUpdateBy() {
		return updateBy;
	}
	public void setUpdateBy(String updateBy) {
		this.updateBy = updateBy;
	}
	public LocalDateTime getUpdateAt() {
		return updateAt;
	}
	public void setUpdateAt(LocalDateTime updateAt) {
		this.updateAt = updateAt;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
}