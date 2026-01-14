package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Rating;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

@Transactional
public class RatingServiceJPA implements RatingService {
    @PersistenceContext
    private EntityManager entityManager;
    @Override
    public void setRating(Rating rating) throws RatingException {
        if((int) Math.round((double)entityManager
                .createNamedQuery("Rating.getRating")
                .setParameter("game", rating.getGame())
                .setParameter("player", rating.getPlayer())
                .getSingleResult()) == 0
        ) {
            entityManager.persist(rating);
        }
        else {
             entityManager
                    .createNamedQuery("Rating.updateRating")
                    .setParameter("rating", rating.getRating())
                    .setParameter("ratedOn", rating.getRatedOn())
                    .setParameter("game", rating.getGame())
                    .setParameter("player", rating.getPlayer())
                    .executeUpdate();
        }
    }

    @Override
    public int getAverageRating(String game) throws RatingException {
        return (int) Math.round((double) entityManager
                .createNamedQuery("Rating.getAverageRating")
                .setParameter("game", game)
                .getSingleResult());
    }

    @Override
    public int getRating(String game, String player) throws RatingException {
        return (int) Math.round((double) entityManager
                .createNamedQuery("Rating.getRating")
                .setParameter("game", game)
                .setParameter("player", player)
                .getSingleResult());
    }

    @Override
    public void reset() throws RatingException {
        entityManager
                .createNamedQuery("Rating.resetRatings")
                .executeUpdate();
    }
}
