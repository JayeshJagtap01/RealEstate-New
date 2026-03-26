package com.magic.DTO;

public class RejectDTO {
	private Long agentId;
    private String reason;
    
	public Long getAgentId() {
		return agentId;
	}
	void setAgentId(Long agentId) {
		this.agentId = agentId;
	}
	public String getReason() {
		return reason;
	}
	void setReason(String reason) {
		this.reason = reason;
	}
	

    private Long notificationId;
    private Long adminId;

    public Long getNotificationId() {
        return notificationId;
    }

    public void setNotificationId(Long notificationId) {
        this.notificationId = notificationId;
    }

    public Long getAdminId() {
        return adminId;
    }

    public void setAdminId(Long adminId) {
        this.adminId = adminId;
    }

}
