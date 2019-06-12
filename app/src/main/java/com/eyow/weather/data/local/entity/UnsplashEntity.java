package com.eyow.weather.data.local.entity;

import com.google.gson.annotations.SerializedName;

import java.util.List;

/**
 * @Desc: ${desc}
 * @author: lsl
 * @Date: 2019/6/12 0012 18:10
 */
public class UnsplashEntity {

    /**
     * id : TV9_9TzHBkE
     * created_at : 2019-06-11T15:33:45-04:00
     * updated_at : 2019-06-12T06:08:46-04:00
     * width : 5866
     * height : 3881
     * color : #FECA84
     * description : null
     * alt_description : null
     * urls : {"raw":"https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&ixid=eyJhcHBfaWQiOjUyMDl9","full":"https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&q=85&fm=jpg&crop=entropy&cs=srgb&ixid=eyJhcHBfaWQiOjUyMDl9","regular":"https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=1080&fit=max&ixid=eyJhcHBfaWQiOjUyMDl9","small":"https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=400&fit=max&ixid=eyJhcHBfaWQiOjUyMDl9","thumb":"https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=200&fit=max&ixid=eyJhcHBfaWQiOjUyMDl9"}
     * links : {"self":"https://api.unsplash.com/photos/TV9_9TzHBkE","html":"https://unsplash.com/photos/TV9_9TzHBkE","download":"https://unsplash.com/photos/TV9_9TzHBkE/download","download_location":"https://api.unsplash.com/photos/TV9_9TzHBkE/download"}
     * categories : []
     * sponsored : false
     * sponsored_by : null
     * sponsored_impressions_id : null
     * likes : 0
     * liked_by_user : false
     * current_user_collections : []
     * user : {"id":"Ughn-IMbSQs","updated_at":"2019-06-11T15:33:45-04:00","username":"nmatz_99","name":"Nick Matz","first_name":"Nick","last_name":"Matz","twitter_username":null,"portfolio_url":null,"bio":null,"location":"Italy","links":{"self":"https://api.unsplash.com/users/nmatz_99","html":"https://unsplash.com/@nmatz_99","photos":"https://api.unsplash.com/users/nmatz_99/photos","likes":"https://api.unsplash.com/users/nmatz_99/likes","portfolio":"https://api.unsplash.com/users/nmatz_99/portfolio","following":"https://api.unsplash.com/users/nmatz_99/following","followers":"https://api.unsplash.com/users/nmatz_99/followers"},"profile_image":{"small":"https://images.unsplash.com/profile-1557060495896-86cba6cc4be6?ixlib=rb-1.2.1&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32","medium":"https://images.unsplash.com/profile-1557060495896-86cba6cc4be6?ixlib=rb-1.2.1&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64","large":"https://images.unsplash.com/profile-1557060495896-86cba6cc4be6?ixlib=rb-1.2.1&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128"},"instagram_username":null,"total_collections":0,"total_likes":86,"total_photos":16,"accepted_tos":true}
     */

    private String id;
    @SerializedName("created_at")
    private String createdAt;
    @SerializedName("updated_at")
    private String updatedAt;
    private int width;
    private int height;
    private String color;
    private String description;
    @SerializedName("alt_description")
    private String altDescription;
    private Urls urls;
    private Links links;
    private boolean sponsored;
    @SerializedName("sponsored_by")
    private Object sponsored_by;
    @SerializedName("sponsored_impressions_id")
    private String sponsoredImpressionsId;
    private int likes;
    private boolean liked_by_user;
    private User user;
    private List<?> categories;
    @SerializedName("current_user_collections")
    private List<?> currentUserCollections;



    public static class Urls {
        /**
         * raw : https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&ixid=eyJhcHBfaWQiOjUyMDl9
         * full : https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&q=85&fm=jpg&crop=entropy&cs=srgb&ixid=eyJhcHBfaWQiOjUyMDl9
         * regular : https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=1080&fit=max&ixid=eyJhcHBfaWQiOjUyMDl9
         * small : https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=400&fit=max&ixid=eyJhcHBfaWQiOjUyMDl9
         * thumb : https://images.unsplash.com/photo-1560281437-a2d62630bb05?ixlib=rb-1.2.1&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=200&fit=max&ixid=eyJhcHBfaWQiOjUyMDl9
         */

        private String raw;
        private String full;
        private String regular;
        private String small;
        private String thumb;

        public String getRaw() { return raw;}

        public void setRaw(String raw) { this.raw = raw;}

        public String getFull() { return full;}

        public void setFull(String full) { this.full = full;}

        public String getRegular() { return regular;}

        public void setRegular(String regular) { this.regular = regular;}

        public String getSmall() { return small;}

        public void setSmall(String small) { this.small = small;}

        public String getThumb() { return thumb;}

        public void setThumb(String thumb) { this.thumb = thumb;}
    }

    public static class Links {
        /**
         * self : https://api.unsplash.com/photos/TV9_9TzHBkE
         * html : https://unsplash.com/photos/TV9_9TzHBkE
         * download : https://unsplash.com/photos/TV9_9TzHBkE/download
         * download_location : https://api.unsplash.com/photos/TV9_9TzHBkE/download
         */

        private String self;
        private String html;
        private String download;
        private String download_location;

        public String getSelf() { return self;}

        public void setSelf(String self) { this.self = self;}

        public String getHtml() { return html;}

        public void setHtml(String html) { this.html = html;}

        public String getDownload() { return download;}

        public void setDownload(String download) { this.download = download;}

        public String getDownload_location() { return download_location;}

        public void setDownload_location(String download_location) { this.download_location = download_location;}
    }

    public static class User {
        /**
         * id : Ughn-IMbSQs
         * updated_at : 2019-06-11T15:33:45-04:00
         * username : nmatz_99
         * name : Nick Matz
         * first_name : Nick
         * last_name : Matz
         * twitter_username : null
         * portfolio_url : null
         * bio : null
         * location : Italy
         * links : {"self":"https://api.unsplash.com/users/nmatz_99","html":"https://unsplash.com/@nmatz_99","photos":"https://api.unsplash.com/users/nmatz_99/photos","likes":"https://api.unsplash.com/users/nmatz_99/likes","portfolio":"https://api.unsplash.com/users/nmatz_99/portfolio","following":"https://api.unsplash.com/users/nmatz_99/following","followers":"https://api.unsplash.com/users/nmatz_99/followers"}
         * profile_image : {"small":"https://images.unsplash.com/profile-1557060495896-86cba6cc4be6?ixlib=rb-1.2.1&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32","medium":"https://images.unsplash.com/profile-1557060495896-86cba6cc4be6?ixlib=rb-1.2.1&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64","large":"https://images.unsplash.com/profile-1557060495896-86cba6cc4be6?ixlib=rb-1.2.1&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128"}
         * instagram_username : null
         * total_collections : 0
         * total_likes : 86
         * total_photos : 16
         * accepted_tos : true
         */

        private String id;
        private String updated_at;
        private String username;
        private String name;
        private String first_name;
        private String last_name;
        private Object twitter_username;
        private Object portfolio_url;
        private Object bio;
        private String location;
        private LinksX links;
        private ProfileImage profile_image;
        private Object instagram_username;
        private int total_collections;
        private int total_likes;
        private int total_photos;
        private boolean accepted_tos;

        public String getId() { return id;}

        public void setId(String id) { this.id = id;}

        public String getUpdated_at() { return updated_at;}

        public void setUpdated_at(String updated_at) { this.updated_at = updated_at;}

        public String getUsername() { return username;}

        public void setUsername(String username) { this.username = username;}

        public String getName() { return name;}

        public void setName(String name) { this.name = name;}

        public String getFirst_name() { return first_name;}

        public void setFirst_name(String first_name) { this.first_name = first_name;}

        public String getLast_name() { return last_name;}

        public void setLast_name(String last_name) { this.last_name = last_name;}

        public Object getTwitter_username() { return twitter_username;}

        public void setTwitter_username(Object twitter_username) { this.twitter_username = twitter_username;}

        public Object getPortfolio_url() { return portfolio_url;}

        public void setPortfolio_url(Object portfolio_url) { this.portfolio_url = portfolio_url;}

        public Object getBio() { return bio;}

        public void setBio(Object bio) { this.bio = bio;}

        public String getLocation() { return location;}

        public void setLocation(String location) { this.location = location;}

        public LinksX getLinks() { return links;}

        public void setLinks(LinksX links) { this.links = links;}

        public ProfileImage getProfile_image() { return profile_image;}

        public void setProfile_image(ProfileImage profile_image) { this.profile_image = profile_image;}

        public Object getInstagram_username() { return instagram_username;}

        public void setInstagram_username(Object instagram_username) { this.instagram_username = instagram_username;}

        public int getTotal_collections() { return total_collections;}

        public void setTotal_collections(int total_collections) { this.total_collections = total_collections;}

        public int getTotal_likes() { return total_likes;}

        public void setTotal_likes(int total_likes) { this.total_likes = total_likes;}

        public int getTotal_photos() { return total_photos;}

        public void setTotal_photos(int total_photos) { this.total_photos = total_photos;}

        public boolean isAccepted_tos() { return accepted_tos;}

        public void setAccepted_tos(boolean accepted_tos) { this.accepted_tos = accepted_tos;}

        public static class LinksX {
            /**
             * self : https://api.unsplash.com/users/nmatz_99
             * html : https://unsplash.com/@nmatz_99
             * photos : https://api.unsplash.com/users/nmatz_99/photos
             * likes : https://api.unsplash.com/users/nmatz_99/likes
             * portfolio : https://api.unsplash.com/users/nmatz_99/portfolio
             * following : https://api.unsplash.com/users/nmatz_99/following
             * followers : https://api.unsplash.com/users/nmatz_99/followers
             */

            private String self;
            private String html;
            private String photos;
            private String likes;
            private String portfolio;
            private String following;
            private String followers;

            public String getSelf() { return self;}

            public void setSelf(String self) { this.self = self;}

            public String getHtml() { return html;}

            public void setHtml(String html) { this.html = html;}

            public String getPhotos() { return photos;}

            public void setPhotos(String photos) { this.photos = photos;}

            public String getLikes() { return likes;}

            public void setLikes(String likes) { this.likes = likes;}

            public String getPortfolio() { return portfolio;}

            public void setPortfolio(String portfolio) { this.portfolio = portfolio;}

            public String getFollowing() { return following;}

            public void setFollowing(String following) { this.following = following;}

            public String getFollowers() { return followers;}

            public void setFollowers(String followers) { this.followers = followers;}
        }

        public static class ProfileImage {
            /**
             * small : https://images.unsplash.com/profile-1557060495896-86cba6cc4be6?ixlib=rb-1.2.1&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32
             * medium : https://images.unsplash.com/profile-1557060495896-86cba6cc4be6?ixlib=rb-1.2.1&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64
             * large : https://images.unsplash.com/profile-1557060495896-86cba6cc4be6?ixlib=rb-1.2.1&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128
             */

            private String small;
            private String medium;
            private String large;

            public String getSmall() { return small;}

            public void setSmall(String small) { this.small = small;}

            public String getMedium() { return medium;}

            public void setMedium(String medium) { this.medium = medium;}

            public String getLarge() { return large;}

            public void setLarge(String large) { this.large = large;}
        }
    }
}
