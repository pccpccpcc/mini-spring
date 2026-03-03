package com.minis;

import java.util.Comparator;

public class EntType implements Comparator<EntType> {
  public Double score;
  public Integer entTypeScore;
  public Integer legalRepNameScore;

  public EntType(Double score, Integer entTypeScore, Integer legalRepNameScore) {
    this.score = score;
    this.entTypeScore = entTypeScore;
    this.legalRepNameScore = legalRepNameScore;
  }

  public Double getScore() {
    return score;
  }

  public void setScore(Double score) {
    this.score = score;
  }

  public Integer getEntTypeScore() {
    return entTypeScore;
  }

  public void setEntTypeScore(Integer entTypeScore) {
    this.entTypeScore = entTypeScore;
  }

  public Integer getLegalRepNameScore() {
    return legalRepNameScore;
  }

  public void setLegalRepNameScore(Integer legalRepNameScore) {
    this.legalRepNameScore = legalRepNameScore;
  }

  @Override
  public int compare(EntType o1, EntType o2) {
    if (o1.legalRepNameScore > o2.legalRepNameScore) {
      return 1;
    } else if (o1.legalRepNameScore < o2.legalRepNameScore) {
      return -1;
    } else if (o1.entTypeScore > o2.entTypeScore) {
      return 1;
    } else if (o1.entTypeScore < o2.entTypeScore) {
      return -1;
    } else {
      return o1.score.compareTo(score);
    }


  }
}
