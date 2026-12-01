package org.jax.mgi.fe.datamodel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** This is the base class for terms related to other terms.
 * @author jsb
 * This class provides common fields for related-term objects, including
 * data for the term and about the relationship.
 */

@Entity
@Table(name="term_to_term")
public class RelatedTermForward {
    private int uniqueKey;
    private int termKey;
    private VocabTerm relatedTerm;
    private String relationshipType;
    private String evidence;

    /*---- Getters and Setters ----*/

    @Id
    @Column(name="unique_key")
    public int getUniqueKey() {
		return uniqueKey;
    }

    public void setUniqueKey(int uniqueKey) {
    	this.uniqueKey = uniqueKey;
    }

    @Column(name="term_key_1")
    public int getTermKey() {
    	return termKey;
    }

    public void setTermKey(int termKey) {
    	this.termKey = termKey;
    }

	@ManyToOne (targetEntity=VocabTerm.class, fetch=FetchType.LAZY)
    @JoinColumn(name="term_key_2")
    public VocabTerm getRelatedTerm() {
		return relatedTerm;
	}

	public void setRelatedTerm(VocabTerm relatedTerm) {
		this.relatedTerm = relatedTerm;
	}

    @Column(name="relationship_type")
	public String getRelationshipType() {
		return relationshipType;
	}

	public void setRelationshipType(String relationshipType) {
		this.relationshipType = relationshipType;
	}

    @Column(name="evidence")
	public String getEvidence() {
		return evidence;
	}

	public void setEvidence(String evidence) {
		this.evidence = evidence;
	}
}
