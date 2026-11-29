@FunctionalInterface
interface shareAction{
    void share(ShareFile file);
}

class ShareFile{
    String name;

    ShareFile(String name){
        this.name = name;
    }

//    String getName(){
//        return this.name;
//    }
}


public class ShareButton {
    static void main() {
        ShareFile photo = new ShareFile("Jaques.png");
        ShareFile song = new ShareFile("yahweh.mp3");

        shareAction instagram = file -> {
            System.out.println("sharing to instagram " + file.name );
        };

        shareAction whatsapp = file -> {
            System.out.println("sharing to whatsapp " + file.name );
        };

        shareAction mail = file -> {
            System.out.println("sharing to email " + file.name );
        };

        shareOnSmartphone(photo, instagram);
        shareOnSmartphone(song, whatsapp);
        shareOnSmartphone(photo, mail);

    }

    static void shareOnSmartphone(ShareFile file, shareAction action) {
        System.out.println("Tapped on the share button");
        action.share(file);
    }

}
