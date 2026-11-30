CREATE TABLE recipe_rating
(
    id        BIGINT AUTO_INCREMENT,
    id_user   BIGINT NOT NULL,
    id_recipe BIGINT NOT NULL,
    rating    INT    NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_recipe_rating UNIQUE (id_user, id_recipe),
    CONSTRAINT fk_recipe_rating_user FOREIGN KEY (id_user)
        REFERENCES app_user (id),
    CONSTRAINT fk_recipe_rating_recipe FOREIGN KEY (id_recipe)
        REFERENCES recipe (id)
        ON DELETE CASCADE
);
