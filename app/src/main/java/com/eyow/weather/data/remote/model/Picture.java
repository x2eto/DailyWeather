package com.eyow.weather.data.remote.model;

import java.util.List;

/**
 * Created by lsl on 2017/1/19.
 */
public class Picture {

    /**
     * id : hzy7jRlMJPc
     * created_at : 2017-01-22T23:21:24-05:00
     * width : 3024
     * height : 2267
     * color : #D9E1DA
     * downloads : 54
     * likes : 7
     * liked_by_user : false
     * exif : {"make":"Apple","model":"iPhone","exposure_time":"1/4000","aperture":"2.2","focal_length":"4.15","iso":25}
     * location : {"title":"Meeru Island Resort & Spa, Maldives","name":"Meeru Island Resort & Spa","city":null,
     * "country":"Maldives","position":{"latitude":4.4532793,"longitude":73.7168927}}
     * current_user_collections : []
     * urls : {"raw":"https://images.unsplash.com/photo-1485145189046-4d44a29117f3","full":"https://images.unsplash
     * .com/photo-1485145189046-4d44a29117f3?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&s=33ef6beaeca8195d7fe144225ad6d931","regular":"https://images.unsplash
     * .com/photo-1485145189046-4d44a29117f3?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=1080&fit=max&s=046287afc622a6bafc69c79292a8d5ee",
     * "small":"https://images.unsplash.com/photo-1485145189046-4d44a29117f3?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=400&fit=max&s=6be8a691fdb0114fc8394c6116b78aff",
     * "thumb":"https://images.unsplash.com/photo-1485145189046-4d44a29117f3?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=200&fit=max&s=728c567afe96670155e0fe9c2868b9fb"}
     * categories : []
     * links : {"self":"https://api.unsplash.com/photos/hzy7jRlMJPc","html":"http://unsplash.com/photos/hzy7jRlMJPc",
     * "download":"http://unsplash.com/photos/hzy7jRlMJPc/download","download_location":"https://api.unsplash
     * .com/photos/hzy7jRlMJPc/download"}
     * user : {"id":"9eRScQR5H5g","username":"sydsujuaan","name":"Syd Sujuaan","first_name":"Syd",
     * "last_name":"Sujuaan","portfolio_url":"http://sydsujuaan.com","bio":"Destination photographer from Maldives.
     * 🇲🇻\r\nMore on Instagram: @Annihilatereality","location":"Maldives","total_likes":30,"total_photos":12,
     * "total_collections":1,"profile_image":{"small":"https://images.unsplash
     * .com/profile-1484639279029-84fed66ad1eb?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32&s=7304816d315e810b7809e5e951383322",
     * "medium":"https://images.unsplash.com/profile-1484639279029-84fed66ad1eb?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64&s=ef0ab3c1d923510e8851ca22b4cea33b",
     * "large":"https://images.unsplash.com/profile-1484639279029-84fed66ad1eb?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128&s=35ef67a44ca3de00bb3c0deacbdd34e2"},
     * "links":{"self":"https://api.unsplash.com/users/sydsujuaan","html":"http://unsplash.com/@sydsujuaan",
     * "photos":"https://api.unsplash.com/users/sydsujuaan/photos","likes":"https://api.unsplash
     * .com/users/sydsujuaan/likes","portfolio":"https://api.unsplash.com/users/sydsujuaan/portfolio",
     * "following":"https://api.unsplash.com/users/sydsujuaan/following","followers":"https://api.unsplash.com/users/sydsujuaan/followers"}}
     */

    public String id;
    public String created_at;
    public int width;
    public int height;
    public String color;
    public int downloads;
    public int likes;
    public boolean liked_by_user;
    public ExifEntity exif;
    public LocationEntity location;
    public UrlsEntity urls;
    public LinksEntity links;
    public UserEntity user;
    public List<?> current_user_collections;
    public List<?> categories;

    public static class ExifEntity {
        /**
         * make : Apple
         * model : iPhone
         * exposure_time : 1/4000
         * aperture : 2.2
         * focal_length : 4.15
         * iso : 25
         */

        public String make;
        public String model;
        public String exposure_time;
        public String aperture;
        public String focal_length;
        public int iso;
    }

    public static class LocationEntity {
        /**
         * title : Meeru Island Resort & Spa, Maldives
         * name : Meeru Island Resort & Spa
         * city : null
         * country : Maldives
         * position : {"latitude":4.4532793,"longitude":73.7168927}
         */

        public String title;
        public String name;
        public Object city;
        public String country;
        public PositionEntity position;

        public static class PositionEntity {
            /**
             * latitude : 4.4532793
             * longitude : 73.7168927
             */

            public double latitude;
            public double longitude;
        }
    }

    public static class UrlsEntity {
        /**
         * raw : https://images.unsplash.com/photo-1485145189046-4d44a29117f3
         * full : https://images.unsplash.com/photo-1485145189046-4d44a29117f3?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&s=33ef6beaeca8195d7fe144225ad6d931
         * regular : https://images.unsplash.com/photo-1485145189046-4d44a29117f3?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=1080&fit=max&s=046287afc622a6bafc69c79292a8d5ee
         * small : https://images.unsplash.com/photo-1485145189046-4d44a29117f3?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=400&fit=max&s=6be8a691fdb0114fc8394c6116b78aff
         * thumb : https://images.unsplash.com/photo-1485145189046-4d44a29117f3?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=200&fit=max&s=728c567afe96670155e0fe9c2868b9fb
         */

        public String raw;
        public String full;
        public String regular;
        public String small;
        public String thumb;
    }

    public static class LinksEntity {
        /**
         * self : https://api.unsplash.com/photos/hzy7jRlMJPc
         * html : http://unsplash.com/photos/hzy7jRlMJPc
         * download : http://unsplash.com/photos/hzy7jRlMJPc/download
         * download_location : https://api.unsplash.com/photos/hzy7jRlMJPc/download
         */

        public String self;
        public String html;
        public String download;
        public String download_location;
    }

    public static class UserEntity {
        /**
         * id : 9eRScQR5H5g
         * username : sydsujuaan
         * name : Syd Sujuaan
         * first_name : Syd
         * last_name : Sujuaan
         * portfolio_url : http://sydsujuaan.com
         * bio : Destination photographer from Maldives. 🇲🇻
         More on Instagram: @Annihilatereality
         * location : Maldives
         * total_likes : 30
         * total_photos : 12
         * total_collections : 1
         * profile_image : {"small":"https://images.unsplash.com/profile-1484639279029-84fed66ad1eb?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32&s=7304816d315e810b7809e5e951383322",
         * "medium":"https://images.unsplash.com/profile-1484639279029-84fed66ad1eb?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64&s=ef0ab3c1d923510e8851ca22b4cea33b",
         * "large":"https://images.unsplash.com/profile-1484639279029-84fed66ad1eb?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128&s=35ef67a44ca3de00bb3c0deacbdd34e2"}
         * links : {"self":"https://api.unsplash.com/users/sydsujuaan","html":"http://unsplash.com/@sydsujuaan",
         * "photos":"https://api.unsplash.com/users/sydsujuaan/photos","likes":"https://api.unsplash
         * .com/users/sydsujuaan/likes","portfolio":"https://api.unsplash.com/users/sydsujuaan/portfolio",
         * "following":"https://api.unsplash.com/users/sydsujuaan/following","followers":"https://api.unsplash
         * .com/users/sydsujuaan/followers"}
         */

        public String id;
        public String username;
        public String name;
        public String first_name;
        public String last_name;
        public String portfolio_url;
        public String bio;
        public String location;
        public int total_likes;
        public int total_photos;
        public int total_collections;
        public ProfileImageEntity profile_image;
        public LinksEntityX links;

        public static class ProfileImageEntity {
            /**
             * small : https://images.unsplash.com/profile-1484639279029-84fed66ad1eb?ixlib=rb-0.3.5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32&s=7304816d315e810b7809e5e951383322
             * medium : https://images.unsplash.com/profile-1484639279029-84fed66ad1eb?ixlib=rb-0.3.5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64&s=ef0ab3c1d923510e8851ca22b4cea33b
             * large : https://images.unsplash.com/profile-1484639279029-84fed66ad1eb?ixlib=rb-0.3.5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128&s=35ef67a44ca3de00bb3c0deacbdd34e2
             */

            public String small;
            public String medium;
            public String large;
        }

        public static class LinksEntityX {
            /**
             * self : https://api.unsplash.com/users/sydsujuaan
             * html : http://unsplash.com/@sydsujuaan
             * photos : https://api.unsplash.com/users/sydsujuaan/photos
             * likes : https://api.unsplash.com/users/sydsujuaan/likes
             * portfolio : https://api.unsplash.com/users/sydsujuaan/portfolio
             * following : https://api.unsplash.com/users/sydsujuaan/following
             * followers : https://api.unsplash.com/users/sydsujuaan/followers
             */

            public String self;
            public String html;
            public String photos;
            public String likes;
            public String portfolio;
            public String following;
            public String followers;
        }
    }
}
