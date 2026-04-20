package lottery

import com.google.inject.AbstractModule

class LotteryBinder extends AbstractModule {

def configure () {
bind (classOf[com.iteration3.smile.kplay.action.AuthSpi] ).to (classOf[AuthSpiCode] );
bind(classOf[com.iteration3.smile.kplay.action.AccessLogSpi]).to(classOf[AccessLogSpiCode]);
}
}

