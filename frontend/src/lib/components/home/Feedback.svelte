<script lang="ts">
    import {m} from '#i18n';
    import Title from '#lib/components/common/Title.svelte';
    import Icon from "#icon";

    let rating = $state(-1)

    function rate(i: number) {
        rating = i
    }
</script>

<section id="feedback" class="nav-safe mb-32">
    <Title index={10}>{m.feedbackFeedback()}</Title>

    <form class="flex flex-col space-y-2">
        <span>{m.feedbackHaveYouEnjoyedThe()}</span>
        <div>
            {#each Array(5) , i}
                <button type="button" class="cursor-pointer" onclick={() => rate(i)}>
                    <Icon name="Star" fill={rating >= i ? "var(--color-primary)" : "none"}/>
                </button>
            {/each}
        </div>
        <label class="floating-label">
            <input class="input" type="text" placeholder={m.feedbackWriteAMessage()}/>
            <span>{m.feedbackFeedback()}</span>
        </label>
        <button type="submit" class="btn w-fit" disabled={rating == -1}>{m.feedbackSendFeedback()}</button>
    </form>
</section>
