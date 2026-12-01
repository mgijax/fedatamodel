package org.jax.mgi.fe.datamodel.phenotype;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="mp_annotation_note")
public class MPAnnotationNote {
	private Integer mpNoteKey;
	private String note;
	
	@Column(name="note")
	public String getNote()
	{
		return note;
	}
	public void setNote(String note)
	{
		this.note=note;
	}

	@Id
    @Column(name="mp_note_key")
	public Integer getMpNoteKey()
	{
		return this.mpNoteKey;
	}

	public void setMpNoteKey(Integer key)
	{
		this.mpNoteKey=key;
	}
}
