

package com.metastay.lotterydomain.domainlogic

import com.iteration3.smile._
import com.iteration3.Smile._
import com.metastay.lotterydomain.LotteryDomainObject._
import com.metastay.lotterymongo.lottery.LotteryQuery





class LotteryDomainLogicCode extends LotteryDomainLogic   {
	override def lotteryNameExists (lotteryName:String):Boolean =
		LotteryQuery().lotteryName.equalsIgnoreCase(lotteryName).exists

	override def participantExist(lotteryName: String, participantName: String): Boolean =
		LotteryQuery().lotteryName.is(lotteryName).participantList.contains(participantName).exists

	override def participantCount(lotteryName: String): Int =
		LotteryQuery().lotteryName.is(lotteryName).findOne.get.participantList.size

	override def isOpenToRun(lotteryName: String): Boolean = LotteryQuery().lotteryName.is(lotteryName).open.is(true).exists
}

     