CREATE TABLE titles (
                        id BIGSERIAL PRIMARY KEY,
                        name VARCHAR(150) NOT NULL,
                        description TEXT,
                        duration_seconds INT NOT NULL,
                        genres VARCHAR(255),
                        video_asset_url TEXT NOT NULL,
                        thumbnail_url TEXT,
                        created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

INSERT INTO titles (name, description, duration_seconds, genres, video_asset_url, thumbnail_url) VALUES
                                                                                                     ('Big Buck Bunny', 'A giant rabbit takes revenge on three bullying rodents.', 596, 'Animation,Comedy', 'https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4', 'https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/images/BigBuckBunny.png'),
                                                                                                     ('Sintel', 'A girl searches for the dragon she once befriended.', 888, 'Animation,Fantasy', 'https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4', 'https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/images/Sintel.png'),
                                                                                                     ('Tears of Steel', 'Scientists try to save the future from robots.', 734, 'Sci-Fi,Action', 'https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4', 'https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/images/TearsOfSteel.png');