package main.java;

/**
 * <p>L'interface Observer</p>
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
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
