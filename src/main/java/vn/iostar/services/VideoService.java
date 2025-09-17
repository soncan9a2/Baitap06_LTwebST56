package vn.iostar.services;

import java.util.List;

import vn.iostar.entity.Video;

public interface VideoService {
	void insert(Video video);
	void update(Video video);
	void delete(int videoId) throws Exception;
	Video findById(int videoId);
	List<Video> findAll();
	List<Video> findByTitle(String title);
	List<Video> findByCategory(int categoryId);
	List<Video> findByUser(int userId);
	List<Video> findAll(int page, int pagesize);
	int count();
}
