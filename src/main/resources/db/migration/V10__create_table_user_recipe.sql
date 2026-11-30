CREATE TABLE user_recipe
(
    id        BIGINT AUTO_INCREMENT,
    id_user   BIGINT NOT NULL,
    id_recipe BIGINT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_user_recipe UNIQUE (id_user, id_recipe),
    CONSTRAINT fk_user_recipe_user FOREIGN KEY (id_user)
        REFERENCES app_user (id),
    CONSTRAINT fk_user_recipe_recipe FOREIGN KEY (id_recipe)
        REFERENCES recipe (id)
        ON DELETE CASCADE
);