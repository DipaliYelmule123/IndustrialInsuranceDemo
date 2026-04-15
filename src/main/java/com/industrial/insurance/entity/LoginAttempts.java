package com.industrial.insurance.entity

;import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="login_attempts")
public class LoginAttempts {
	  @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private int attemptCount;

	    @OneToOne
	    @JoinColumn(name = "user_id")
	    private User user;

	    public LoginAttempts() {
	    }

	    public Long getId() {
	        return id;
	    }

	    public int getAttemptCount() {
	        return attemptCount;
	    }

	    public void setAttemptCount(int attemptCount) {
	        this.attemptCount = attemptCount;
	    }

	    public User getUser() {
	        return user;
	    }

	    public void setUser(User user) {
	        this.user = user;
	    }
}

