package main.java;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>La classe qui gere un subject.</p>
 * @author Hocine CHEBOUT
 * @author Manel BOUMANSOUR
 * @author Illies DOUHAB
 * @author Paul-Louis GOMIS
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
		for (Observer o : attached) {
			o.update(this);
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
