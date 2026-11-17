CREATE TABLE recipe
(
    id           BIGINT AUTO_INCREMENT,
    title        VARCHAR(100)  NOT NULL,
    type         VARCHAR(50)   NOT NULL,
    ingredients  VARCHAR(1000) NOT NULL,
    instructions VARCHAR(4000) NOT NULL,
    created_at   DATETIME      NOT NULL,
    id_author    BIGINT        NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_recipe_author FOREIGN KEY (id_author)
        REFERENCES app_user (id)
);