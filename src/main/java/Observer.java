package main.java;

/**
 * <p>L'interface Observer</p>
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
 */
public interface Observer {

  /**
   * update
   * @param subj le subject
   */
  public void update(Subject subj);

  /**
   * update
   * @param subj le sujet
   * @param data la donnée
   */
  public void update(Subject subj, Object data);

}
