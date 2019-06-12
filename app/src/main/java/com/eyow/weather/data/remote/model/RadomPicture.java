package com.eyow.weather.data.remote.model;

import java.util.List;

/**
 * Created by lsl on 2016/12/23.
 */
public class RadomPicture {

    /**
     * id : lAjPSof6X_o
     * created_at : 2014-12-11T17:51:01-05:00
     * width : 2048
     * height : 1154
     * color : #534940
     * downloads : 3590
     * likes : 30
     * liked_by_user : false
     * exif : {"make":"","model":null,"exposure_time":null,"aperture":null,"focal_length":null,"iso":null}
     * current_user_collections : []
     * urls : {"raw":"https://images.unsplash.com/photo-1418338249065-dfea5ee97c3e","full":"https://images.unsplash
     * .com/photo-1418338249065-dfea5ee97c3e?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&s=8025b70fac174d85b8d1d64b5f34cd02","regular":"https://images.unsplash
     * .com/photo-1418338249065-dfea5ee97c3e?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=1080&fit=max&s=7560417d8ef403332c89ee2fdc9258df",
     * "small":"https://images.unsplash.com/photo-1418338249065-dfea5ee97c3e?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=400&fit=max&s=e8daa3888cbf50ed21a0aa53c65c78ea",
     * "thumb":"https://images.unsplash.com/photo-1418338249065-dfea5ee97c3e?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=200&fit=max&s=99b33aacb0719643c639a4dafba318cb"}
     * categories : [{"id":2,"title":"Buildings","photo_count":22897,"links":{"self":"https://api.unsplash
     * .com/categories/2","photos":"https://api.unsplash.com/categories/2/photos"}}]
     * links : {"self":"https://api.unsplash.com/photos/lAjPSof6X_o","html":"http://unsplash.com/photos/lAjPSof6X_o",
     * "download":"http://unsplash.com/photos/lAjPSof6X_o/download","download_location":"https://api.unsplash
     * .com/photos/lAjPSof6X_o/download"}
     * user : {"id":"2vgkMQj4kSk","username":"keenangrams","name":"Keenan Constance","first_name":"Keenan",
     * "last_name":"Constance","portfolio_url":"http://keenangrams.tumblr.com","bio":"","location":null,
     * "total_likes":4,"total_photos":5,"total_collections":3,"profile_image":{"small":"https://images.unsplash
     * .com/placeholder-avatars/extra-large.jpg?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32&s=0ad68f44c4725d5a3fda019bab9d3edc",
     * "medium":"https://images.unsplash.com/placeholder-avatars/extra-large.jpg?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64&s=356bd4b76a3d4eb97d63f45b818dd358",
     * "large":"https://images.unsplash.com/placeholder-avatars/extra-large.jpg?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128&s=ee8bbf5fb8d6e43aaaa238feae2fe90d"},
     * "links":{"self":"https://api.unsplash.com/users/keenangrams","html":"http://unsplash.com/@keenangrams",
     * "photos":"https://api.unsplash.com/users/keenangrams/photos","likes":"https://api.unsplash
     * .com/users/keenangrams/likes","portfolio":"https://api.unsplash.com/users/keenangrams/portfolio",
     * "following":"https://api.unsplash.com/users/keenangrams/following","followers":"https://api.unsplash.com/users/keenangrams/followers"}}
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
    public UrlsEntity urls;
    public LinksEntity links;
    public UserEntity user;
    public List<?> current_user_collections;
    public List<CategoriesEntity> categories;

    public static class ExifEntity {
        /**
         * make :
         * model : null
         * exposure_time : null
         * aperture : null
         * focal_length : null
         * iso : null
         */

        public String make;
        public Object model;
        public Object exposure_time;
        public Object aperture;
        public Object focal_length;
        public Object iso;
    }

    public static class UrlsEntity {
        /**
         * raw : https://images.unsplash.com/photo-1418338249065-dfea5ee97c3e
         * full : https://images.unsplash.com/photo-1418338249065-dfea5ee97c3e?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&s=8025b70fac174d85b8d1d64b5f34cd02
         * regular : https://images.unsplash.com/photo-1418338249065-dfea5ee97c3e?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=1080&fit=max&s=7560417d8ef403332c89ee2fdc9258df
         * small : https://images.unsplash.com/photo-1418338249065-dfea5ee97c3e?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=400&fit=max&s=e8daa3888cbf50ed21a0aa53c65c78ea
         * thumb : https://images.unsplash.com/photo-1418338249065-dfea5ee97c3e?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=200&fit=max&s=99b33aacb0719643c639a4dafba318cb
         */

        public String raw;
        public String full;
        public String regular;
        public String small;
        public String thumb;
    }

    public static class LinksEntity {
        /**
         * self : https://api.unsplash.com/photos/lAjPSof6X_o
         * html : http://unsplash.com/photos/lAjPSof6X_o
         * download : http://unsplash.com/photos/lAjPSof6X_o/download
         * download_location : https://api.unsplash.com/photos/lAjPSof6X_o/download
         */

        public String self;
        public String html;
        public String download;
        public String download_location;
    }

    public static class UserEntity {
        /**
         * id : 2vgkMQj4kSk
         * username : keenangrams
         * name : Keenan Constance
         * first_name : Keenan
         * last_name : Constance
         * portfolio_url : http://keenangrams.tumblr.com
         * bio :
         * location : null
         * total_likes : 4
         * total_photos : 5
         * total_collections : 3
         * profile_image : {"small":"https://images.unsplash.com/placeholder-avatars/extra-large.jpg?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32&s=0ad68f44c4725d5a3fda019bab9d3edc",
         * "medium":"https://images.unsplash.com/placeholder-avatars/extra-large.jpg?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64&s=356bd4b76a3d4eb97d63f45b818dd358",
         * "large":"https://images.unsplash.com/placeholder-avatars/extra-large.jpg?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128&s=ee8bbf5fb8d6e43aaaa238feae2fe90d"}
         * links : {"self":"https://api.unsplash.com/users/keenangrams","html":"http://unsplash.com/@keenangrams",
         * "photos":"https://api.unsplash.com/users/keenangrams/photos","likes":"https://api.unsplash
         * .com/users/keenangrams/likes","portfolio":"https://api.unsplash.com/users/keenangrams/portfolio",
         * "following":"https://api.unsplash.com/users/keenangrams/following","followers":"https://api.unsplash
         * .com/users/keenangrams/followers"}
         */

        public String id;
        public String username;
        public String name;
        public String first_name;
        public String last_name;
        public String portfolio_url;
        public String bio;
        public Object location;
        public int total_likes;
        public int total_photos;
        public int total_collections;
        public ProfileImageEntity profile_image;
        public LinksEntityX links;

        public static class ProfileImageEntity {
            /**
             * small : https://images.unsplash.com/placeholder-avatars/extra-large.jpg?ixlib=rb-0.3
             * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32&s=0ad68f44c4725d5a3fda019bab9d3edc
             * medium : https://images.unsplash.com/placeholder-avatars/extra-large.jpg?ixlib=rb-0.3
             * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64&s=356bd4b76a3d4eb97d63f45b818dd358
             * large : https://images.unsplash.com/placeholder-avatars/extra-large.jpg?ixlib=rb-0.3
             * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128&s=ee8bbf5fb8d6e43aaaa238feae2fe90d
             */

            public String small;
            public String medium;
            public String large;
        }

        public static class LinksEntityX {
            /**
             * self : https://api.unsplash.com/users/keenangrams
             * html : http://unsplash.com/@keenangrams
             * photos : https://api.unsplash.com/users/keenangrams/photos
             * likes : https://api.unsplash.com/users/keenangrams/likes
             * portfolio : https://api.unsplash.com/users/keenangrams/portfolio
             * following : https://api.unsplash.com/users/keenangrams/following
             * followers : https://api.unsplash.com/users/keenangrams/followers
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

    public static class CategoriesEntity {
        /**
         * id : 2
         * title : Buildings
         * photo_count : 22897
         * links : {"self":"https://api.unsplash.com/categories/2","photos":"https://api.unsplash.com/categories/2/photos"}
         */

        public int id;
        public String title;
        public int photo_count;
        public LinksEntityXX links;

        public static class LinksEntityXX {
            /**
             * self : https://api.unsplash.com/categories/2
             * photos : https://api.unsplash.com/categories/2/photos
             */

            public String self;
            public String photos;
        }
    }
}
