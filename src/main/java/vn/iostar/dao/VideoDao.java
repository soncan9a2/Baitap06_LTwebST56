package vn.iostar.dao;

import java.util.List;

import vn.iostar.entity.Video;

public interface VideoDao {
	int count();
	List<Video> findByTitle(String title);
	List<Video> findByCategory(int categoryId);
	List<Video> findByUser(int userId);
	List<Video> findAll(int page, int pagesize);
	List<Video> findAll();
	Video findById(int videoId);
	void delete(int videoId) throws Exception;
	void update(Video video);
	void insert(Video video);
}
