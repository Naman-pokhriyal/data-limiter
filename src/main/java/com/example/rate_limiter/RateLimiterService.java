//package com.example.rate_limiter;
//
//import java.util.concurrent.ConcurrentHashMap;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//import org.springframework.stereotype.Service;
//
//@Service
//public class RateLimiterService {
//	private static final Logger logger = LoggerFactory.getLogger(RateLimiterService.class);
//	ConcurrentHashMap<String, TokenBucket> map = new ConcurrentHashMap<>();
//	final int TOKEN_LIMIT = 10;
//	final double REFILL_RATE = 0.0000333;
//	
//	
//	public void fillCompute(String sid) {
//		long curTime = System.currentTimeMillis();
//		TokenBucket uToken = map.getOrDefault(sid, new TokenBucket(10,curTime));
//		map.put(sid, uToken);
//		int newTokens = (int)((curTime - uToken.getTime())*REFILL_RATE)-1;
//		uToken.setCount(newTokens);
//		logger.info("Request count:: "+uToken.getCount()+" times:"+curTime+";"+ uToken.getTime());
//		if(uToken.getCount() == 0) return;
//		uToken.setTime(curTime);
//	}
//	
//	public boolean isAllowed(String sid) {
//		fillCompute(sid);
//		if(map.get(sid).getCount() <= 0) return false;
//		return true;
//	}
//}
//
//class TokenBucket{
//	final int MAX_TOKENS = 10;
//	int count;
//	long time;
//	
//	TokenBucket(int count, long time){
//		this.count = count;
//		this.time = time;
//	}
//
//	public int getCount() {
//		return count;
//	}
//
//	public void setCount(int count) {
//		this.count = Math.min(count+this.count, MAX_TOKENS);
//		if(this.count<0) this.count =0;
//	}
//
//	public long getTime() {
//		return time;
//	}
//
//	public void setTime(long time) {
//		this.time = time;
//	}
//	
//	
//	
//}
