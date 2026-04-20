
package com.metastay.lotterystream
import org.scalatest._
import org.junit.runner.RunWith
import org.scalatest.junit.JUnitRunner
import com.iteration3.Smile._
import com.iteration3.smile._
import com.metastay.lotterystream.stream._


class LotteryStreamTestSuite extends FunSuite with SmilePerTest {

  test("test1", Tag("event")) {
    val created = LotteryCreated("Loto", 2000)
    LotteryStreamWriter.appendEvent(created)
    val ramAdded = ParticipantAdded("Loto", "ram")
    LotteryStreamWriter.appendEvent(ramAdded)
    val johnAdded = ParticipantAdded("Loto", "john")
    LotteryStreamWriter.appendEvent(johnAdded)
    val ran = LotteryRan("Loto", "john")
    LotteryStreamWriter.appendEvent(ran)
  }

  test("test2", Tag("read")) {
    LotteryStreamReader.countEstimated.println
  }

}
      