package com.nit.entity;

import lombok.Data;

@Data
public class HolidayPolicy {
	int maxLeave;
	boolean carryForward;
	int paidLeaves;

}
