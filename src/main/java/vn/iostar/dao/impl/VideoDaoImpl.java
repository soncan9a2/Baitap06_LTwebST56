package vn.iostar.dao.impl;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;
import vn.iostar.configs.JPAConfig;
import vn.iostar.dao.VideoDao;
import vn.iostar.entity.Video;

public class VideoDaoImpl implements VideoDao {

	@Override
	public void insert(Video video) {
		EntityManager enma = JPAConfig.getEntityManager();
		EntityTransaction trans = enma.getTransaction();
		try {
			trans.begin();
			enma.persist(video);
			trans.commit();
		} catch (Exception e) {
			e.printStackTrace();
			if (trans.isActive()) {
				trans.rollback();
			}
			throw e;
		} finally {
			enma.close();
		}
	}

	@Override
	public void update(Video video) {
		EntityManager enma = JPAConfig.getEntityManager();
		EntityTransaction trans = enma.getTransaction();
		try {
			trans.begin();
			enma.merge(video);
			trans.commit();
		} catch (Exception e) {
			e.printStackTrace();
			trans.rollback();
			throw e;
		} finally {
			enma.close();
		}
	}

	@Override
	public void delete(int videoId) throws Exception {
		EntityManager enma = JPAConfig.getEntityManager();
		EntityTransaction trans = enma.getTransaction();
		try {
			trans.begin();
			Video video = enma.find(Video.class, videoId);
			if (video != null) {
				enma.remove(video);
			} else {
				throw new Exception("Không tìm thấy video");
			}
			trans.commit();
		} catch (Exception e) {
			e.printStackTrace();
			trans.rollback();
			throw e;
		} finally {
			enma.close();
		}
	}

	@Override
	public Video findById(int videoId) {
		EntityManager enma = JPAConfig.getEntityManager();
		String jpql = "SELECT v FROM Video v LEFT JOIN FETCH v.category LEFT JOIN FETCH v.user WHERE v.videoId = :videoId";
		TypedQuery<Video> query = enma.createQuery(jpql, Video.class);
		query.setParameter("videoId", videoId);
		List<Video> list = query.getResultList();
		enma.close();
		return list.isEmpty() ? null : list.get(0);
	}

	@Override
	public List<Video> findAll() {
		EntityManager enma = JPAConfig.getEntityManager();
		String jpql = "SELECT v FROM Video v LEFT JOIN FETCH v.category LEFT JOIN FETCH v.user";
		TypedQuery<Video> query = enma.createQuery(jpql, Video.class);
		List<Video> list = query.getResultList();
		enma.close();
		return list;
	}

	@Override
	public List<Video> findAll(int page, int pagesize) {
		EntityManager enma = JPAConfig.getEntityManager();
		TypedQuery<Video> query = enma.createNamedQuery("Video.findAll", Video.class);
		query.setFirstResult(page * pagesize);
		query.setMaxResults(pagesize);
		List<Video> list = query.getResultList();
		enma.close();
		return list;
	}

	@Override
	public List<Video> findByTitle(String title) {
		EntityManager enma = JPAConfig.getEntityManager();
		TypedQuery<Video> query = enma.createNamedQuery("Video.findByTitle", Video.class);
		query.setParameter("title", "%" + title + "%");
		List<Video> list = query.getResultList();
		enma.close();
		return list;
	}

	@Override
	public List<Video> findByCategory(int categoryId) {
		EntityManager enma = JPAConfig.getEntityManager();
		TypedQuery<Video> query = enma.createNamedQuery("Video.findByCategory", Video.class);
		query.setParameter("categoryId", categoryId);
		List<Video> list = query.getResultList();
		enma.close();
		return list;
	}

	@Override
	public List<Video> findByUser(int userId) {
		EntityManager enma = JPAConfig.getEntityManager();
		TypedQuery<Video> query = enma.createNamedQuery("Video.findByUser", Video.class);
		query.setParameter("userId", userId);
		List<Video> list = query.getResultList();
		enma.close();
		return list;
	}

	@Override
	public int count() {
		EntityManager enma = JPAConfig.getEntityManager();
		String jpql = "SELECT count(v) FROM Video v";
		Query query = enma.createQuery(jpql);
		int count = ((Long) query.getSingleResult()).intValue();
		enma.close();
		return count;
	}
}
