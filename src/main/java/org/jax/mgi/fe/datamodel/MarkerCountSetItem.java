package org.jax.mgi.fe.datamodel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * MarkerCountSetItem
 * @author jsb
 * This extends the CountSetItem class, so most of its methods come from
 * that class.  This particular class is for count sets related to markers.
 */
@Entity
@Table (name="marker_count_sets")
public class MarkerCountSetItem extends CountSetItem {

    protected Integer markerKey;

    // ================= Getters and Setters ===================== //

	@Column(name="marker_key")
	public Integer getMarkerKey() {
		return markerKey;
	}

	public void setMarkerKey(Integer markerKey) {
		this.markerKey = markerKey;
	}

	@Override
	public String toString() {
		return "MarkerCountSetItem ["
				+ (markerKey != null ? "markerKey=" + markerKey + ", " : "")
				+ "count=" + count + ", "
				+ (countType != null ? "countType=" + countType + ", " : "")
				+ "sequenceNum=" + sequenceNum + ", "
				+ (setType != null ? "setType=" + setType + ", " : "")
				+ "uniqueKey=" + uniqueKey + "]";
	}
}
