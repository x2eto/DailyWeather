package com.eyow.weather.data.remote.model;

import android.net.Uri;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

/**
 * Created by lsl on 2016/12/23.
 */
@Entity(tableName = "unsplash", primaryKeys = ("id"))
public class UnSplash implements Serializable {

    public static final String UNKNOW = "unknow";

    /**
     * id : z55CR_d0ayg
     * created_at : 2016-12-22T04:28:36-05:00
     * width : 5680
     * height : 3787
     * color : #EDE1E2
     * likes : 98
     * liked_by_user : false
     * user : {"id":"b_9ibdOaHks","username":"andrewtneel","name":"Andrew Neel","first_name":"Andrew",
     * "last_name":"Neel","portfolio_url":"https://andrewtneel.com","bio":"Pursuing photography professionally and
     * encouraging others to chase their dreams\r\n// contact: hello@andrewtneel.com","location":"Greensboro, North
     * Carolina","total_likes":840,"total_photos":31,"total_collections":8,"profile_image":{"small":"https://images
     * .unsplash.com/profile-1473219669468-c26d33387cd3?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32&s=c7d5dbf0f5b199738bba8917d2fa61c1",
     * "medium":"https://images.unsplash.com/profile-1473219669468-c26d33387cd3?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64&s=ee198ab62b56686edcb2442c0bf974ac",
     * "large":"https://images.unsplash.com/profile-1473219669468-c26d33387cd3?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128&s=aa5d0a99eddfeb39e2cacb59809d06b4"},
     * "links":{"self":"https://api.unsplash.com/users/andrewtneel","html":"http://unsplash.com/@andrewtneel",
     * "photos":"https://api.unsplash.com/users/andrewtneel/photos","likes":"https://api.unsplash
     * .com/users/andrewtneel/likes","portfolio":"https://api.unsplash.com/users/andrewtneel/portfolio",
     * "following":"https://api.unsplash.com/users/andrewtneel/following","followers":"https://api.unsplash
     * .com/users/andrewtneel/followers"}}
     * current_user_collections : []
     * urls : {"raw":"https://images.unsplash.com/photo-1482398650355-d4c6462afa0e","full":"https://images.unsplash
     * .com/photo-1482398650355-d4c6462afa0e?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&s=24b7deead2ec44450703ccd9db4ee524","regular":"https://images.unsplash
     * .com/photo-1482398650355-d4c6462afa0e?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=1080&fit=max&s=dc57729d9a365ab4678a134ab601e314",
     * "small":"https://images.unsplash.com/photo-1482398650355-d4c6462afa0e?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=400&fit=max&s=b7b8d8f449e9abdd5f9b249a7cd27f5f",
     * "thumb":"https://images.unsplash.com/photo-1482398650355-d4c6462afa0e?ixlib=rb-0.3
     * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=200&fit=max&s=06c0b7e961e05d2eaac5b1ba6695a399"}
     * categories : []
     * links : {"self":"https://api.unsplash.com/photos/z55CR_d0ayg","html":"http://unsplash.com/photos/z55CR_d0ayg",
     * "download":"http://unsplash.com/photos/z55CR_d0ayg/download","download_location":"https://api.unsplash
     * .com/photos/z55CR_d0ayg/download"}
     */

    @SerializedName("id")
    public String id;
    @SerializedName("created_at")
    public String createdAt;
    public int width;
    public int height;
    public String color;
    public int downloads;
    public int likes;
    @SerializedName("liked_by_user")
    public boolean likedByUser;
    public Exif exif;
    public Location location;
    public UnSplashUser user;
    public Urls urls;
    public Links links;
    @SerializedName("current_user_collections")
    public List<?> currentUserCollections;
    public List<?> categories;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getDownloads() {
        return downloads;
    }

    public void setDownloads(int downloads) {
        this.downloads = downloads;
    }

    public int getLikes() {
        return likes;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    public boolean isLikedByUser() {
        return likedByUser;
    }

    public void setLikedByUser(boolean likedByUser) {
        this.likedByUser = likedByUser;
    }

    public Exif getExif() {
        return exif;
    }

    public void setExif(Exif exif) {
        this.exif = exif;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public UnSplashUser getUser() {
        return user;
    }

    public void setUser(UnSplashUser user) {
        this.user = user;
    }

    public Urls getUrls() {
        return urls;
    }

    public void setUrls(Urls urls) {
        this.urls = urls;
    }

    public Links getLinks() {
        return links;
    }

    public void setLinks(Links links) {
        this.links = links;
    }

    public List<?> getCurrentUserCollections() {
        return currentUserCollections;
    }

    public void setCurrentUserCollections(List<?> currentUserCollections) {
        this.currentUserCollections = currentUserCollections;
    }

    public List<?> getCategories() {
        return categories;
    }

    public void setCategories(List<?> categories) {
        this.categories = categories;
    }

    /**
     * <br> data.
     */

    public int getRegularWidth() {
        try {
            int w = Integer.parseInt(Uri.parse(urls.regular).getQueryParameter("w"));
            return w == 0 ? 1080 : w;
        } catch (NumberFormatException e) {
            return 1080;
        }
    }


    public int getRegularHeight() {
        int w = getRegularWidth();
        return (int) (1.0 * height * w / width);
    }


    public String getCreatedAt() {
        return createdAt.split("T")[0];
    }


    public static class Exif implements Serializable {
        /**
         * make : Nikon
         * model : NIKON D7200
         * exposure_time : 1/4000
         * aperture : 5.6
         * focal_length : 250
         * iso : 400
         */

        public String make;
        public String model;
        public String exposure_time;
        public String aperture;
        public String focal_length;
        public int iso;


        public String getModel() {
            if (model == null || model.length() == 0) {
                return UNKNOW;
            }
            return model;
        }


        public String getExposure_time() {
            if (model == null || model.length() == 0) {
                return UNKNOW;
            }
            return exposure_time;
        }


        public String getAperture() {
            if (model == null || model.length() == 0) {
                return UNKNOW;
            }
            return aperture;
        }


        public String getFocal_length() {
            if (model == null || model.length() == 0) {
                return UNKNOW;
            }
            return focal_length;
        }
    }

    public static class UnSplashUser implements Serializable {
        /**
         * id : b_9ibdOaHks
         * username : andrewtneel
         * name : Andrew Neel
         * first_name : Andrew
         * last_name : Neel
         * portfolio_url : https://andrewtneel.com
         * bio : Pursuing photography professionally and encouraging others to chase their dreams
         * // contact: hello@andrewtneel.com
         * location : Greensboro, North Carolina
         * total_likes : 840
         * total_photos : 31
         * total_collections : 8
         * profile_image : {"small":"https://images.unsplash.com/profile-1473219669468-c26d33387cd3?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32&s=c7d5dbf0f5b199738bba8917d2fa61c1",
         * "medium":"https://images.unsplash.com/profile-1473219669468-c26d33387cd3?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64&s=ee198ab62b56686edcb2442c0bf974ac",
         * "large":"https://images.unsplash.com/profile-1473219669468-c26d33387cd3?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128&s=aa5d0a99eddfeb39e2cacb59809d06b4"}
         * links : {"self":"https://api.unsplash.com/users/andrewtneel","html":"http://unsplash.com/@andrewtneel",
         * "photos":"https://api.unsplash.com/users/andrewtneel/photos","likes":"https://api.unsplash
         * .com/users/andrewtneel/likes","portfolio":"https://api.unsplash.com/users/andrewtneel/portfolio",
         * "following":"https://api.unsplash.com/users/andrewtneel/following","followers":"https://api.unsplash
         * .com/users/andrewtneel/followers"}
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
        public ProfileImage profile_image;
        public Links links;

        public static class ProfileImage implements Serializable {
            /**
             * small : https://images.unsplash.com/profile-1473219669468-c26d33387cd3?ixlib=rb-0.3
             * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=32&w=32&s=c7d5dbf0f5b199738bba8917d2fa61c1
             * medium : https://images.unsplash.com/profile-1473219669468-c26d33387cd3?ixlib=rb-0.3
             * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=64&w=64&s=ee198ab62b56686edcb2442c0bf974ac
             * large : https://images.unsplash.com/profile-1473219669468-c26d33387cd3?ixlib=rb-0.3
             * .5&q=80&fm=jpg&crop=faces&cs=tinysrgb&fit=crop&h=128&w=128&s=aa5d0a99eddfeb39e2cacb59809d06b4
             */

            public String small;
            public String medium;
            public String large;
        }

        public static class Links implements Serializable {
            /**
             * self : https://api.unsplash.com/users/andrewtneel
             * html : http://unsplash.com/@andrewtneel
             * photos : https://api.unsplash.com/users/andrewtneel/photos
             * likes : https://api.unsplash.com/users/andrewtneel/likes
             * portfolio : https://api.unsplash.com/users/andrewtneel/portfolio
             * following : https://api.unsplash.com/users/andrewtneel/following
             * followers : https://api.unsplash.com/users/andrewtneel/followers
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

    public static class Location {
        /**
         * title : Meeru Island Resort & Spa, Maldives
         * name : Meeru Island Resort & Spa
         * city : null
         * country : Maldives
         * position : {"latitude":4.4532793,"longitude":73.7168927}
         */

        public String title;
        public String name;
        public String city;
        public String country;
        public Position position;


        public Object getCity() {
            if (city == null || city.length() == 0) {
                return UNKNOW;
            }
            return city;
        }


        public String getCountry() {
            if (country == null || country.length() == 0) {
                return UNKNOW;
            }
            return country;
        }


        public static class Position {
            /**
             * latitude : 4.4532793
             * longitude : 73.7168927
             */

            public double latitude;
            public double longitude;
        }
    }

    public static class Urls implements Serializable {
        /**
         * raw : https://images.unsplash.com/photo-1482398650355-d4c6462afa0e
         * full : https://images.unsplash.com/photo-1482398650355-d4c6462afa0e?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&s=24b7deead2ec44450703ccd9db4ee524
         * regular : https://images.unsplash.com/photo-1482398650355-d4c6462afa0e?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=1080&fit=max&s=dc57729d9a365ab4678a134ab601e314
         * small : https://images.unsplash.com/photo-1482398650355-d4c6462afa0e?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=400&fit=max&s=b7b8d8f449e9abdd5f9b249a7cd27f5f
         * thumb : https://images.unsplash.com/photo-1482398650355-d4c6462afa0e?ixlib=rb-0.3
         * .5&q=80&fm=jpg&crop=entropy&cs=tinysrgb&w=200&fit=max&s=06c0b7e961e05d2eaac5b1ba6695a399
         */

        public String raw;
        public String full;
        public String regular;
        public String small;
        public String thumb;
    }

    public static class Links implements Serializable {
        /**
         * self : https://api.unsplash.com/photos/z55CR_d0ayg
         * html : http://unsplash.com/photos/z55CR_d0ayg
         * download : http://unsplash.com/photos/z55CR_d0ayg/download
         * download_location : https://api.unsplash.com/photos/z55CR_d0ayg/download
         */

        public String self;
        public String html;
        public String download;
        public String download_location;
    }
}
