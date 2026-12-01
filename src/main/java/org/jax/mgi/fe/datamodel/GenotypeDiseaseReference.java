package org.jax.mgi.fe.datamodel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="genotype_disease_reference")
public class GenotypeDiseaseReference 
{
	private int uniqueKey;
	private String jnumID;
	private int sequenceNum;
	
	@Id
	@Column(name="unique_key")
	public int getUniqueKey() {
		return uniqueKey;
	}
	public void setUniqueKey(int uniqueKey) {
		this.uniqueKey = uniqueKey;
	}
	@Column(name="jnum_id")
	public String getJnumID() {
		return jnumID;
	}
	public void setJnumID(String jnum) {
		this.jnumID = jnum;
	}
	@Column(name="sequence_num")
	public int getSequenceNum() {
		return sequenceNum;
	}
	public void setSequenceNum(int sequenceNum) {
		this.sequenceNum = sequenceNum;
	}
	
	
}
