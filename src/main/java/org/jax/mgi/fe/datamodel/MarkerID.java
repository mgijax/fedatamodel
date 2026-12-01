package org.jax.mgi.fe.datamodel;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;

import org.hibernate.annotations.BatchSize;

/**
 * MarkerID
 * @author mhall
 * This extends the general AccessionID Class.  As such most of its methods
 * come from that class.
 */
@Entity
@Table (name="marker_id")
public class MarkerID extends AccessionID {
	private int markerKey;
	private int sequenceNum;
	private int isForOtherDbSection;
	private List<MarkerIDOtherMarker> otherMarkers;

    // ================= Getters and Setters ===================== //
	
	@Column(name="is_for_other_db_section")
	public int getIsForOtherDbSection() {
		return isForOtherDbSection;
	}

	@Column(name="marker_key")
	public int getMarkerKey() {
		return markerKey;
	}

	@OneToMany(targetEntity=MarkerIDOtherMarker.class)
	@JoinColumn(name="marker_id_key")
	//@BatchSize(size=250)
	@OrderBy("symbol")
	public List<MarkerIDOtherMarker> getOtherMarkers() {
		return otherMarkers;
	}
	
	@Column(name="sequence_num")
	public int getSequenceNum() {
		return sequenceNum;
	}

	public void setIsForOtherDbSection(int isForOtherDbSection) {
		this.isForOtherDbSection = isForOtherDbSection;
	}

	public void setMarkerKey(int markerKey) {
		this.markerKey = markerKey;
	}

	public void setOtherMarkers(List<MarkerIDOtherMarker> otherMarkers) {
		this.otherMarkers = otherMarkers;
	}

	public void setSequenceNum(int sequenceNum) {
		this.sequenceNum = sequenceNum;
	}

	@Override
	public String toString() {
		return "MarkerID [markerKey=" + markerKey + ", "
				+ (accID != null ? "accID=" + accID + ", " : "")
				+ "isPreferred=" + isPreferred + ", isPrivate=" + isPrivate
				+ ", "
				+ (logicalDB != null ? "logicalDB=" + logicalDB + ", " : "")
				+ "uniqueKey=" + uniqueKey + "]";
	}
}
