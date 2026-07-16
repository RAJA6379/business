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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "payment_Details")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class PaymentEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private int payment_id;
    @Column(name = "transaction_type")
	private long transactiontype;
    @Column(name = "amount")
	private double amount;
    @Column(name = "remark")
	private String remark;
    @Column(name = "active_Flag")
	private int activeflag;
    @Column(name = "update_By")
	private String updateby;
    @Column(name = "update_At")
	private LocalDateTime updateat;
    @ManyToOne(cascade = CascadeType.ALL) 
    @JoinColumn(name="userid")
    private UserEntity userEntity;
	public UserEntity getUserEntity() {
	return userEntity;
    }
    public void setUserEntity(UserEntity userEntity) {
	this.userEntity = userEntity;
    }
	public int getPayment_id() {
		return payment_id;
	}
	public void setPayment_id(int payment_id) {
		this.payment_id = payment_id;
	}
	public int getId() {
		return payment_id;
	}
	public void setId(int id) {
		this.payment_id = id;
	}
	public long getTransactiontype() {
		return transactiontype;
	}
	public void setTransactiontype(long transactiontype) {
		this.transactiontype = transactiontype;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public String getRemark() {
		return remark;
	}
	public void setRemark(String remark) {
		this.remark = remark;
	}
	public int getActiveflag() {
		return activeflag;
	}
	public void setActiveflag(int activeflag) {
		this.activeflag = activeflag;
	}
	public String getUpdateby() {
		return updateby;
	}
	public void setUpdateby(String updateby) {
		this.updateby = updateby;
	}
	public LocalDateTime getUpdateat() {
		return updateat;
	}
	public void setUpdateat(LocalDateTime updateat) {
		this.updateat = updateat;
	}
	
}
