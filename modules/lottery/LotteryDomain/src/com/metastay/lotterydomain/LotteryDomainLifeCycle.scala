
package com.metastay.lotterydomain

import com.iteration3.Smile._
import com.iteration3.smile._

class LotteryDomainLifeCycle extends com.metastay.lotterydomain.LotteryDomainLifeCycleTrait {

  // override def onStart():Unit= {} and override def onStop():Unit = {}

  

   override def onServerStart(): Unit = {
      startAllCommandQueues()
   }

   override def onServerStop():Unit = {
      stopAllCommandQueues()
   }

     
}
     