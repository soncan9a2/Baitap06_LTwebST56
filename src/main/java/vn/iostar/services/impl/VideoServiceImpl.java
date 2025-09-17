package vn.iostar.services.impl;

import java.util.List;

import vn.iostar.dao.VideoDao;
import vn.iostar.dao.impl.VideoDaoImpl;
import vn.iostar.entity.Video;
import vn.iostar.services.VideoService;

public class VideoServiceImpl implements VideoService {
	VideoDao videoDao = new VideoDaoImpl();

	@Override
	public void insert(Video video) {
		videoDao.insert(video);
	}

	@Override
	public void update(Video video) {
		videoDao.update(video);
	}

	@Override
	public void delete(int videoId) throws Exception {
		videoDao.delete(videoId);
	}

	@Override
	public Video findById(int videoId) {
		return videoDao.findById(videoId);
	}

	@Override
	public List<Video> findAll() {
		return videoDao.findAll();
	}

	@Override
	public List<Video> findByTitle(String title) {
		return videoDao.findByTitle(title);
	}

	@Override
	public List<Video> findByCategory(int categoryId) {
		return videoDao.findByCategory(categoryId);
	}

	@Override
	public List<Video> findByUser(int userId) {
		return videoDao.findByUser(userId);
	}

	@Override
	public List<Video> findAll(int page, int pagesize) {
		return videoDao.findAll(page, pagesize);
	}

	@Override
	public int count() {
		return videoDao.count();
	}
}
