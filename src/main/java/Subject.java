package main.java;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>La classe qui gere un subject.</p>
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public abstract class Subject {
	/**
	 *
	 */
	protected List<Observer> attached;

	/**
	 * Constructeur de la class Subject
	 */
	protected Subject() {
		attached = new ArrayList<>();
	}

	/**
	 * attach
	 * @param obs l'observer a attacher
	 */
	public void attach(Observer obs) {
		if (! attached.contains(obs)) {
			attached.add(obs);
		}
	}

	/**
	 * detach
	 * @param obs l'observer a détacher
	 */
	public void detach(Observer obs) {
		if (attached.contains(obs)) {
			attached.remove(obs);
		}
	}

	/**
	 * notify
	 */
	protected void notifyObservers() {
		List<Observer> copyOfObservers = new ArrayList<>(attached);
		for (Observer observer : copyOfObservers) {
			observer.update(this);
		}

	}

	/**
	 * notify
	 * @param data la donnée a notifier
	 * @see Object
	 */
	protected void notifyObservers(Object data) {
		for (Observer o : attached) {
			o.update(this, data);
		}
	}

}
