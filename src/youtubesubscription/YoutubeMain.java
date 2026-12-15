package youtubesubscription;

import youtubesubscription.Observer.MobileSubscriber;
import youtubesubscription.observable.YouTubeChannelSubject;

public class YoutubeMain {
    public static void main(String[] args) {
        YouTubeChannelSubject allSubscribers=new YouTubeChannelSubject();
        MobileSubscriber mb1=new MobileSubscriber("7272362172",allSubscribers);
        MobileSubscriber mb2=new MobileSubscriber("7272362171",allSubscribers);
        MobileSubscriber mb3=new MobileSubscriber("7272362174",allSubscribers);
        MobileSubscriber mb4=new MobileSubscriber("7272362175",allSubscribers);
        allSubscribers.subscribe(mb1);
        allSubscribers.subscribe(mb2);
        allSubscribers.subscribe(mb3);
        allSubscribers.subscribe(mb4);
        allSubscribers.uploadVideo("http://youtube.com?name=21ewqk29010k");



    }
}
