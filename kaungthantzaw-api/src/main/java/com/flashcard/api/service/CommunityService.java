package com.flashcard.api.service;

import com.flashcard.api.dto.RatingRequest;
import java.util.*;

public interface CommunityService {
    String join(Long id);
    String unjoin(Long id);
    String favorite(Long id);
    String unfavorite(Long id);
    List<Map<String,Object>> favorites();
    Map<String,Object> rate(Long id, RatingRequest r);
    List<Map<String,Object>> ratings(Long id);
    List<Map<String,Object>> joined();
}
