package com.flashcard.api.servicelmpl;
import com.flashcard.api.service.CommunityService; import com.flashcard.api.dto.RatingRequest;import com.flashcard.api.entity.*;import com.flashcard.api.enums.*;import com.flashcard.api.util.ApiException;import com.flashcard.api.repository.*;import com.flashcard.api.service.CurrentUserService;import lombok.RequiredArgsConstructor;import org.springframework.stereotype.Service;import org.springframework.transaction.annotation.Transactional;import java.util.*;
@Service @RequiredArgsConstructor public class CommunityServiceImpl implements CommunityService {private final DeckRepository decks;private final FavoriteRepository favorites;private final RatingRepository ratings;private final UserJoinedDeckRepository joins;private final CurrentUserService current;private Deck publicDeck(Long id){Deck d=decks.findById(id).orElseThrow(()->ApiException.notFound("Deck not found"));if(d.getVisibility()!=Visibility.PUBLIC||d.getStatus()!=DeckStatus.PUBLISHED)throw ApiException.notFound("Public deck not found");return d;}
@Transactional @Override
public String join(Long id){User u=current.get();Deck d=publicDeck(id);if(d.getUser().getId().equals(u.getId()))throw ApiException.badRequest("You already own this deck");if(joins.findByUserIdAndDeckId(u.getId(),id).isEmpty()){UserJoinedDeck j=new UserJoinedDeck();j.setUser(u);j.setDeck(d);joins.save(j);}return "Deck joined successfully";}
@Transactional @Override
public String unjoin(Long id){User u=current.get();UserJoinedDeck j=joins.findByUserIdAndDeckId(u.getId(),id).orElseThrow(()->ApiException.notFound("Joined deck not found"));joins.delete(j);return "Deck unjoined";}
@Transactional @Override
public String favorite(Long id){User u=current.get();Deck d=publicDeck(id);if(favorites.existsByUserIdAndDeckId(u.getId(),id))return "Deck is already in favorites";Favorite f=new Favorite();f.setUser(u);f.setDeck(d);favorites.save(f);return "Added to favorites";}
@Transactional @Override
public String unfavorite(Long id){User u=current.get();Favorite f=favorites.findByUserIdAndDeckId(u.getId(),id).orElseThrow(()->ApiException.notFound("Favorite not found"));favorites.delete(f);return "Removed from favorites";}
@Transactional(readOnly=true) @Override
public List<Map<String,Object>> favorites(){return favorites.findByUserIdOrderByCreatedAtDesc(current.get().getId()).stream().map(f->Map.<String,Object>of("deckId",f.getDeck().getId(),"title",f.getDeck().getTitle(),"createdAt",f.getCreatedAt())).toList();}
@Transactional @Override
public Map<String,Object> rate(Long id,RatingRequest r){User u=current.get();Deck d=publicDeck(id);Rating rating=ratings.findByUserIdAndDeckId(u.getId(),id).orElseGet(()->{Rating x=new Rating();x.setUser(u);x.setDeck(d);return x;});rating.setStars(r.stars());rating.setComment(r.comment());ratings.save(rating);return Map.of("message","Rating saved","stars",rating.getStars());}
@Transactional(readOnly=true) @Override
public List<Map<String,Object>> ratings(Long id){publicDeck(id);return ratings.findByDeckIdOrderByCreatedAtDesc(id).stream().map(r->Map.<String,Object>of("username",r.getUser().getUsername(),"stars",r.getStars(),"comment",r.getComment()==null?"":r.getComment(),"createdAt",r.getCreatedAt())).toList();}
@Transactional(readOnly=true) @Override
public List<Map<String,Object>> joined(){return joins.findByUserIdOrderByJoinedAtDesc(current.get().getId()).stream().map(j->Map.<String,Object>of("deckId",j.getDeck().getId(),"title",j.getDeck().getTitle(),"joinedAt",j.getJoinedAt())).toList();}}
