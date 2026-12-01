package org.jax.mgi.fe.datamodel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * AlleleGenotypeAssociation
 * @author jsb
 * This object represents the association of a genotype and an allele,
 * including an optional qualifier describing the association.
 */
@Entity
@Table(name="allele_to_genotype")
public class AllelePhenoGenotypeAssociation {
    
	private int uniqueKey;
	private Genotype genotype;
	private String qualifier;
	
	// ================= Getters and Setters ===================== //
	@OneToOne(targetEntity = Genotype.class, fetch = FetchType.EAGER)
	@JoinColumn (name="genotype_key")
	public Genotype getGenotype() {
		return genotype;
	}

	@Column(name="qualifier")
	public String getQualifier() {
		return qualifier;
	}

	@Id
	@Column(name="allele_genotype_key")
	public int getUniqueKey() {
		return uniqueKey;
	}

	public void setGenotype(Genotype genotype) {
		this.genotype = genotype;
	}

	public void setQualifier(String qualifier) {
		this.qualifier = qualifier;
	}

	public void setUniqueKey(int uniqueKey) {
		this.uniqueKey = uniqueKey;
	}
}
