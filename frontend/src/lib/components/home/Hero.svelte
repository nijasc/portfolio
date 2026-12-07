<script lang="ts">
    import { m } from '#i18n';
    import { onMount } from 'svelte';
    import Icon from '#icon';
    import { icons } from '#lib/ktor-svelte/icons.ts';

    const targetText = 'This project was made completely without Artificial Intelligence.';
    let twText: string = $state(targetText.charAt(0));
    const btnTargetText = 'Read why';
    let twBtnText: string = $state('');
    let showBtnIcon = $state(false);

    onMount(async () => {
        await animateTextTypewriter(targetText);
        await animateTextTypewriter(btnTargetText, true);
    });

    async function animateTextTypewriter(target: string, btn: boolean = false) {
        for (let i = 0; i < target.length; i++) {
            await sleep(50);
            if (btn) {
                twBtnText += target.charAt(i);
            } else {
                twText += target.charAt(i + 1);
            }
        }
        if (btn) {
            await sleep(50);
            showBtnIcon = true;
        }
    }

    async function sleep(ms: number): Promise<void> {
        return new Promise((resolve) => setTimeout(resolve, ms));
    }
</script>

<section id="#hero" class="w-full h-screen flex justify-center items-center">
    <div class="flex flex-col justify-center items-center uppercase">
        <span class="text-[12rem] tracking-[3rem]">{m.heroWelcome()}</span>
        <span>{twText}</span>
        <a href="#about-project" class="flex flex-row space-x-2">
            <span>{twBtnText}</span>
            {#if showBtnIcon}
                <Icon class="translate-y-1/3" size={16} name={icons.CornerRightDown?.name} />
            {/if}
        </a>
    </div>
</section>
