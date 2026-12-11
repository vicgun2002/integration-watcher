package com.vicgun.integrationwatcher.dto;

public class ExecutionStatsResponse {

    private long success;
    private long error;
    private long retry;
    private long pending;
    private long total;
	public long getSuccess() {
		return success;
	}
	public void setSuccess(long success) {
		this.success = success;
	}
	public long getError() {
		return error;
	}
	public void setError(long error) {
		this.error = error;
	}
	public long getRetry() {
		return retry;
	}
	public void setRetry(long retry) {
		this.retry = retry;
	}
	public long getPending() {
		return pending;
	}
	public void setPending(long pending) {
		this.pending = pending;
	}
	public long getTotal() {
		return total;
	}
	public void setTotal(long total) {
		this.total = total;
	}
    
    
	
}
