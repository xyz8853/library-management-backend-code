package library.com.pk.service;

import java.util.List;

import library.com.pk.entity.ReturnBookInfo;

public interface ReturnBookInfoService {
		public abstract String addReturnBookInfo(ReturnBookInfo returbBookInfo);
		public abstract List<ReturnBookInfo> getAllReturnBookInfo();
		public abstract List<ReturnBookInfo> getByUserId(Long userId);
}
